import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.Session;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.jsoup.Jsoup;

import javafx.event.ActionEvent;
import javafx.scene.paint.Color;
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
	// Dateiauswahl und fügt sie der Variablen inputFile hinzu
	private void load(ActionEvent e) throws IOException, MessagingException {
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Choose email file");
		inputFile = fileChooser.showOpenDialog(view.getStage());
		if (inputFile != null) {
        	view.txtFrom.setText(model.read(inputFile).senderEmail);
        	view.txtTo.setText(model.read(inputFile).to);
        	view.txtSubject.setText(model.read(inputFile).subject);
        	view.txtContent.setText(model.read(inputFile).content);
        	
        	// Berechnet den Score als Prozentzahl 
    		DecimalFormat formater = new DecimalFormat("00.00%");
    		
    		
    		// Die Farbe des Score ändert sich je nach Höhe
    		double score = model.score(model.read(inputFile));
        	view.lblScore.setText(formater.format(model.score(model.read(inputFile))));
        	view.progressSpam.setProgress(score);
        	
        	if (score <= 0.25) {
        		view.lblScore.setTextFill(Color.GREEN);
        		view.progressSpam.setStyle("-fx-accent: green");
        	}
        	else if (score > 0.25 && score <= 0.50) {
        		view.lblScore.setTextFill(Color.ORANGE);
        		view.progressSpam.setStyle("-fx-accent: orange");
        	}
        	else if (score > 0.50 && score <= 0.75) {
        		view.lblScore.setTextFill(Color.BROWN);
        		view.progressSpam.setStyle("-fx-accent: brown");
        	}
        	else {
        		view.lblScore.setTextFill(Color.RED);
        		view.progressSpam.setStyle("-fx-accent: red");
        	}
		}
	}

}
