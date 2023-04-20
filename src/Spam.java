import javafx.application.Application;
import javafx.stage.Stage;

public class Spam extends Application {
	private SpamModel model;
	private SpamView view;
	private SpamController controller;

	public static void main(String[] args) {
		launch();

	}

	@Override
	public void start(Stage stage) throws Exception {
		model = new SpamModel();
		view = new SpamView(stage, model);
		controller = new SpamController(model, view);
		view.start();
		
		
		
	}

}
