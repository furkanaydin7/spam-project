import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javafx.stage.FileChooser;

public class SpamModel {
	private File inputFile = null;
	
	public Email read(File inputFile) {
		Email email = null;
		
		//liest den Inhalt einer Datei mit dem Namen "inputFile" und gibt den Inhalt der Datei aus
		if (inputFile != null) {
			try (FileReader reader = new FileReader(inputFile);
                BufferedReader br = new BufferedReader(reader)) {
				
                String line = br.readLine();
                
                String senderName = "";
                String senderEmail = "";
                String to = "";
                String subject = "";
                String content = "";
                
                // liest und extrahiert Zeilen aus einem Textdokument
                while (line != null) {
                	
                    Pattern pattern = Pattern.compile("([a-zA-Z0-9_.-]+)@([a-zA-Z0-9_.-]+[a-zA-Z])");
                    Matcher matcher = pattern.matcher(line); //https://forum.tutorials7.com/1517/extract-emails-in-java
                	
                	if (line.startsWith("From:")) {
                		if (matcher.find()) {
                			senderName = line.substring(6, line.indexOf(matcher.group()) - 1);
                			senderEmail = matcher.group();
                		}
                	}
                	else if (line.startsWith("To:")) {
                		if (matcher.find()) {
                			to = matcher.group();
                		}
                	}
                	else if (line.startsWith("Subject:")) {
                		subject = line.substring(9);
                	}
                	else if (line.startsWith("<body>")) {
                		content = line + "\n";
                	}
                	line = br.readLine();
                }
                
                email = new Email(senderName, senderEmail, to, subject, content);
                
            } catch (IOException ex) {
                ex.printStackTrace();
            }
			
		}
		
		return email;
	}	
	
	// Spamscore 
	public double score(Email email) {
		double score = 0;
		final double MAX = 7;
		String[] words = {"Sex", "Droge", "$", "Gewinnspiel", "Jetzt klicken"
				+ "Lotterie", "Spende"};
		
		if (!(email.getSenderName().equals(email.getSenderEmail())) || !(email.getSenderEmail().contains(email.getSenderName()))) {
			score++;
		}
		for (String word : words) {
			if (email.getContent().contains(word) || email.getSubject().contains(word)) {
				score++;
			}
		}
		
		score = (100 / MAX) * score;
		
		return score;
	}

}
