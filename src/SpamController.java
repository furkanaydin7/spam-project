import java.io.File;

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

	private void load(ActionEvent e) {
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Choose email file");
		inputFile = fileChooser.showOpenDialog(view.getStage());
		if (inputFile != null) {
			
		}
	}

}
