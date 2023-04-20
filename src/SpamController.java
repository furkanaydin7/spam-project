import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.jsoup.Jsoup;

import javafx.event.ActionEvent;
import javafx.stage.FileChooser;

public class SpamController {
	private SpamModel model;
	private SpamView view;
	private File inputFile = null;
	
	protected SpamController(SpamModel model, SpamView view) {
		this.model = model;
		this.view = view;
		
		view.btnFile.setOnAction(arg0 -> {
			try {
				load(arg0);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (MessagingException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});
	}
	
	/*private void load(ActionEvent e) {
		view.txtContent.setText(model.readContent());
	}*/

	private void load(ActionEvent e) throws IOException, MessagingException {
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Choose email file");
		inputFile = fileChooser.showOpenDialog(view.getStage());
		if (inputFile != null) {
			try (FileReader reader = new FileReader(inputFile);
                BufferedReader br = new BufferedReader(reader)) {
				StringBuilder emailContentBuilder = new StringBuilder();
				
                String line = br.readLine();
                
                while (line != null) {
                	/*if (found) {
                		view.txtContent.appendText(line + "\n");
                	}
                	if (line.startsWith("<body>")) {
                		found = true;
                		view.txtContent.appendText(line + "\n");
                	}
                	if (line.startsWith("Content-Transfer-Encoding") || line.startsWith("Content-ID")) {
                		found = true;
                		
                	}*/
                	
                	emailContentBuilder.append(line);
                    emailContentBuilder.append(System.lineSeparator());
                	
                    Pattern pattern = Pattern.compile("([a-zA-Z0-9_.-]+)@([a-zA-Z0-9_.-]+[a-zA-Z])");
                    Matcher matcher = pattern.matcher(line); //https://forum.tutorials7.com/1517/extract-emails-in-java
                	
                	if (line.startsWith("From:")) {
                		if (matcher.find()) {
                			view.txtFrom.setText(matcher.group());
                		}
                	}
                	else if (line.startsWith("To:")) {
                		if (matcher.find()) {
                			view.txtTo.setText(matcher.group());
                		}
                	}
                	else if (line.startsWith("Subject:")) {
                		view.txtSubject.setText(line.substring(9));
                	}
                	line = br.readLine();
                }
                MimeMessage message = new MimeMessage(null, new ByteArrayInputStream(emailContent.getBytes()));
                String emailContent = getTextFromMessage(message);
                
                // Extrahieren des Inhalts der E-Mail
                Object content = message.getContent();
                
                if (content instanceof Multipart) {
                	view.txtContent.setText(getTextFromMessage(message));
                }
                else if (content instanceof Message) {
                    view.txtContent.setText(getTextFromMessage(message));
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
		}
	}
	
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
	            return result + "\n" + bodyPart.getContent(); // without return, same text appears twice in my tests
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
	
	/*                	if (line.startsWith("From:")) {
                		if (line.contains("<")) {
                			view.txtFrom.setText(line.substring(line.indexOf("<") + 1, line.length() - 1));
                		}
                		else {
                			
                		}
                	}
                	else if (line.startsWith("To:")) {
                		view.txtTo.setText(line.substring(line.indexOf("<") + 1, line.length() - 1));
                	}
                	else if (line.startsWith("Subject:")) {
                		view.txtSubject.setText(line.substring(9));
                	}
       */

}
