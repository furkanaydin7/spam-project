import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import javafx.stage.FileChooser;

public class SpamModel {
	private File inputFile = null;
	
	public String readContent() {
		String line = "";
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Choose email file");
		
		if (inputFile != null) {
			try (FileReader reader = new FileReader(inputFile);
                BufferedReader br = new BufferedReader(reader)) {
				StringBuilder contentBuilder = new StringBuilder();
                line = br.readLine();
                while (line != null) {
                	line = br.readLine();
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
		}
		return line;
	}
	
	public double score(Email email) {
		double score = 0;
		
		if (!(email.getSenderName().equals(email.getSenderEmail()))) {
			score++;
		}
		
		return score;
	}

}
