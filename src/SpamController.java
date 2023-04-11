import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javafx.event.ActionEvent;
import javafx.stage.FileChooser;

public class SpamController {
	private SpamModel model;
	private SpamView view;
	private File inputFile = null;
	
	protected SpamController(SpamModel model, SpamView view) {
		this.model = model;
		this.view = view;
		
		view.btnFile.setOnAction(this::load);
	}
	
	/*private void load(ActionEvent e) {
		view.txtContent.setText(model.readContent());
	}*/

	private void load(ActionEvent e) {
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Choose email file");
		inputFile = fileChooser.showOpenDialog(view.getStage());
		if (inputFile != null) {
			try (FileReader reader = new FileReader(inputFile);
                BufferedReader br = new BufferedReader(reader)) {
				
                String line = br.readLine();
                
                while (line != null) {
                	view.txtContent.appendText(line + "\n");
                	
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
            } catch (IOException ex) {
                ex.printStackTrace();
            }
		}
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
