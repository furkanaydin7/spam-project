
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SpamView {
	private SpamModel model;
	private Stage stage;
	
	protected Label lblFrom;
	protected Label lblTo;
	protected Label lblSubject;
	protected Label lblSpamScore;
	protected Label lblScore;
	protected TextField txtFrom;
	protected TextField txtTo;
	protected TextField txtSubject;
	protected TextArea txtContent;
	protected Button btnFile;
	
	public SpamView(Stage stage, SpamModel model) {
		this.model = model;
		this.stage = stage;
		
		lblFrom = new Label("From: ");
		txtFrom = new TextField();
		lblTo = new Label("To: ");
		txtTo = new TextField();
		lblSubject = new Label("Subject: ");
		txtSubject = new TextField();
		btnFile = new Button("File");
		
		txtContent = new TextArea();
		lblSpamScore = new Label("Spam score: ");
		lblScore = new Label("");
		
		GridPane header = new GridPane();
		header.add(lblFrom, 0, 0); header.add(txtFrom, 1, 0);
		header.add(lblTo, 0, 1); header.add(txtTo, 1, 1);
		header.add(lblSubject, 0, 2); header.add(txtSubject, 1, 2);
		header.add(btnFile, 3, 0);
		
		VBox left = new VBox();
		left.getChildren().addAll(header, txtContent, lblSpamScore);
		
		GridPane root = new GridPane();
		root.add(left, 0, 0);
		//root.add(btnFile, 0, 0);
		//root.add(lblSpamScore, 2, 0);
		root.add(lblScore, 2, 1);
		
		Scene scene = new Scene(root);
		stage.setTitle("Spam Detector");
		scene.getStylesheets().add(getClass().getResource("Style.css").toExternalForm());
		stage.setScene(scene);
		stage.show();
	}
	
	public Stage getStage() {
		return stage;
	}
	
	public void start() {
		stage.show();
	}

}
