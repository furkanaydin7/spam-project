import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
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
	private File inputFile = null;
	
	public Email read(File inputFile) throws MessagingException {
		Email email = null;
		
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
	public String score(Email email) {
		DecimalFormat formater = new DecimalFormat("00.00%");
		String scoreString = "";
		
		double score = 0;
		final double MAX = 7;
		String[] words = {"Sex", "Droge", "$", "Gewinnspiel", "Jetzt klicken"
				+ "Lotterie", "Spende", "Geld", "€", "rezeptfrei", "rezptfrei"};
		
		// Email-Inhalt nach Wörtern in ArrayList suchen
		for (String word : words) {
			if (email.getContent().contains(word) || email.getSubject().contains(word)) {
				score++;
			}
		}
		// Sender und Betreff vergleichen
		if (!(email.getSenderName().equals(email.getSenderEmail())) || !(email.getSenderEmail().contains(email.getSenderName()))) {
			score++;
		}
		// Links mit Sendernamen vergleichen
		String regexPattern = "<a\\s+(?:[^>]*?\\s+)?href=([\"'])(.*?)\\1";
		Pattern pattern = Pattern.compile(regexPattern, Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
		Matcher matcher = pattern.matcher(email.getContent());
		if (matcher.find()) {
			String link = matcher.group();
			
			if (!(link.substring(7).equals(email.getSenderEmail()))) {
				score++;
			}
		}
		
		score = score / MAX;
		scoreString = formater.format(score);
		
		return scoreString;
	}
	
	//https://stackoverflow.com/questions/11240368/how-to-read-text-inside-body-of-mail-using-javax-mail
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

	private String getTextFromMimeMultipart(
	        MimeMultipart mimeMultipart)  throws MessagingException, IOException{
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
