
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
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
	protected ProgressBar progressSpam;
	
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
		progressSpam = new ProgressBar();
		progressSpam.setProgress(0);
		progressSpam.setPrefWidth(250);
		
		GridPane header = new GridPane();
		header.setHgap(10);
		header.add(lblFrom, 0, 0); header.add(txtFrom, 1, 0);
		header.add(lblTo, 2, 0); header.add(txtTo, 3, 0);
		header.add(lblSubject, 4, 0); header.add(txtSubject, 5, 0);
		header.add(btnFile, 6, 0);
		
		GridPane score = new GridPane();
		score.setHgap(10);
		score.add(progressSpam, 0, 0); score.add(lblScore, 1, 0);
		
		VBox root = new VBox();
		root.setSpacing(10);
		root.getChildren().addAll(header, txtContent, lblSpamScore, score);
		VBox.setVgrow(txtContent, Priority.ALWAYS);
		VBox.setVgrow(root, Priority.ALWAYS);
		root.setPadding(new Insets(20));

		
		Scene scene = new Scene(root);
		stage.setTitle("Spam Detector");
		scene.getStylesheets().add(getClass().getResource("Style.css").toExternalForm());
		stage.setScene(scene);
		stage.sizeToScene();
		stage.show();
	

	}
	
	public Stage getStage() {
		return stage;
	}
	
	public void start() {
		stage.show();
	}

}
