import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.jsoup.Jsoup;

import javafx.stage.FileChooser;

public class SpamModel {
	
	public Email read(File inputFile) throws MessagingException {
		Email email = null;
		
		// Liest den Inhalt einer Datei heraus und gibt ihn aus
		if (inputFile != null) {
			try (FileReader reader = new FileReader(inputFile);
                BufferedReader br = new BufferedReader(reader)) {
				
                String line = br.readLine();
                
                String senderName = "";
                String senderEmail = "";
                String to = "";
                String subject = "";
                String content = "";
                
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
                	FileInputStream fileInputStream = new FileInputStream(inputFile);
                	MimeMessage message = new MimeMessage(null, fileInputStream);
                	content = getTextFromMessage(message);
                	
                	line = br.readLine();
                }
                
                email = new Email(senderName, senderEmail, to, subject, content);
                
            } catch (IOException ex) {
                ex.printStackTrace();
            }
			
		}
		
		return email;
	}	
	
	// Spam-Score 
	public double score(Email email) {
		DecimalFormat formater = new DecimalFormat("00.00%");
		String scoreString;
		
		double score = 0;
		double MAX = 24;
		String[] blacklist = {"Sex", "Droge", "$", "Gewinnspiel", "Jetzt klicken"
				+ "Lotterie", "Spende", "spenden", "Geld", "€", "rezeptfrei", "rezptfrei", "Million",
				"Erektion", "Euro", "Dollar", "Jackpot", "Cash", "investieren", "Rezept", 
				"diskret"};
		
		// Email-Inhalt nach Wörtern in Array suchen
		for (String word : blacklist) {
			if (email.getContent().contains(word) || email.getSubject().contains(word)) {
				score++;
			}
		}
		// Sendernamen und Email-Adresse vergleichen
		String[] name = email.getSenderName().toLowerCase().split(" ");
		int count = 0;
		for (String n : name) {
			if (email.getSenderEmail().contains(n)) {
				count++;
			}
		}
		if (count < 1) {
			score++;
		}
		// Links mit Sendernamen vergleichen
        // Wörter auf komische Zeichen prüfen
        String[] words = email.getContent().split("\\s+");
        for (String word : words) {
        	if (word.length() >= 1 && !(word.startsWith("http")) 
        			&& !(word.startsWith("www")) && word.substring(0, word.length()).matches(".*[^a-zA-Z0-9äöüßÄÖÜ<\\/\\->\"«»,'.+:\\[\\]\\(\\)].*")) {
        		MAX++;
        		score++;
        	}
        	// Untersucht http-Links, ob sie zur Sender-E-Mail-Adresse passen
            if (word.startsWith("http")) {
            	int startIndex = word.indexOf("//") + 2;
            	int endIndex = word.indexOf("/", startIndex + 1);
            	if (endIndex < startIndex) {
            		endIndex = word.length();
            	}
            	String http = word.substring(startIndex, endIndex);
            	
            	String[] httpLink = http.split("\\.");
            	int count2 = 0;
            	for (String h : httpLink) {
            		if (email.getSenderEmail().contains(h)) {
            			count2++;
            		}
            	}
            	if (count2 < 1) {
            		score++;
            	}
            }
         // Untersucht www-Links, ob sie zur Sender-E-Mail-Adresse passen
            else if (word.startsWith("www")) {
            	int startIndex = word.indexOf(".") + 1;
            	int endIndex = word.indexOf("/", startIndex + 1);
            	if (endIndex < startIndex) {
            		endIndex = word.length();
            	}
            	String www = word.substring(startIndex, endIndex);
            	
            	String[] wwwLink = www.split("\\.");
            	int count3 = 0;
            	for (String w : wwwLink) {
            		if (email.getSenderEmail().contains(w)) {
            			count3++;
            		}
            	}
            	if (count3 < 1) {
            		score++;
            	}
            }
        }
		
		score = score / MAX;
		scoreString = formater.format(score);
		
		return score;
	}
	
	// https://stackoverflow.com/questions/11240368/how-to-read-text-inside-body-of-mail-using-javax-mail
	// Emails parsen je nach Conent-Type für eine saubere Darstellung
	private String getTextFromMessage(Message message) throws MessagingException, IOException {
	    if (message.isMimeType("text/plain")) {
	        return message.getContent().toString();
	    } 
	    if (message.isMimeType("multipart/*")) {
	        MimeMultipart mimeMultipart = (MimeMultipart) message.getContent();
	        return getTextFromMimeMultipart(mimeMultipart);
	    }
	    if (message.isMimeType("text/html")) {
            return Jsoup.parse(message.getContent().toString()).text();
        }
	    return "";
	}

	private String getTextFromMimeMultipart(MimeMultipart mimeMultipart)  throws MessagingException, IOException {
	    String result = "";
	    for (int i = 0; i < mimeMultipart.getCount(); i++) {
	        BodyPart bodyPart = mimeMultipart.getBodyPart(i);
	        if (bodyPart.isMimeType("text/plain")) {
	            return result + "\n" + bodyPart.getContent();
	        } 
	        result += this.parseBodyPart(bodyPart);
	    }
	    return result;
	}

	private String parseBodyPart(BodyPart bodyPart) throws MessagingException, IOException { 
	    if (bodyPart.isMimeType("text/html")) {
	        return "\n" + org.jsoup.Jsoup
	            .parse(bodyPart.getContent().toString())
	            .text();
	    } 
	    if (bodyPart.getContent() instanceof MimeMultipart){
	        return getTextFromMimeMultipart((MimeMultipart)bodyPart.getContent());
	    }

	    return "";
	}

}
