
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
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
		header.setHgap(10);
		header.add(lblFrom, 0, 0); header.add(txtFrom, 1, 0);
		header.add(lblTo, 2, 0); header.add(txtTo, 3, 0);
		header.add(lblSubject, 4, 0); header.add(txtSubject, 5, 0);
		header.add(btnFile, 6, 0);
		
		VBox left = new VBox();
		left.setSpacing(10);
		left.getChildren().addAll(header, txtContent, lblSpamScore, lblScore);
		VBox.setVgrow(txtContent, Priority.ALWAYS);
		VBox.setVgrow(left, Priority.ALWAYS);
		
		GridPane root = new GridPane();
		GridPane.setHgrow(left, Priority.ALWAYS);
		GridPane.setVgrow(left, Priority.ALWAYS);

		root.setHgap(10);
		root.setVgap(10);
		root.add(left, 0, 0);
		//root.add(btnFile, 0, 0);
		left.setPadding(new Insets(20));

		
		Scene scene = new Scene(root);
		stage.setTitle("Spam Detector");
		scene.getStylesheets().add(getClass().getResource("Style.css").toExternalForm());
		stage.setScene(scene);
		stage.sizeToScene();
		stage.show();
		
		//tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
		//tableView.setRowResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

	}
	
	public Stage getStage() {
		return stage;
	}
	
	public void start() {
		stage.show();
	}

}
