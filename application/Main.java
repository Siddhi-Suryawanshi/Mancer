package application;
	
import Database.DatabaseInitializer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.image.Image;

public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			
			DatabaseInitializer.initialize();
//			AddApps.addAppliction();
			
			// 1. Load the Welcome-Screen (The Shell with Sidebar and Top Bar)
			FXMLLoader loader = new FXMLLoader(getClass().getResource("fxml/Layout-Screen.fxml"));
			BorderPane root = loader.load();

			// 2. Load the initial Home content (The Winget/Wizard fragment)
			// Ensure you have created Home-Screen.fxml in your fxml folder
			Parent homeContent = FXMLLoader.load(getClass().getResource("fxml/Home-Screen.fxml"));
			
			// 3. Set the home content into the center of the shell
			root.setCenter(homeContent);

			// 4. Setup the Scene - Increased size to 1000x700 for better layout
			Scene scene = new Scene(root, 1000, 700);
			
			Image icon = new Image("/Mancer-Logo.png");
			primaryStage.getIcons().add(icon);
			primaryStage.setTitle("Mancer");
			
			// Add the CSS
			scene.getStylesheets().add(getClass().getResource("/Styles/Layout-Screen.css").toExternalForm());
			
			primaryStage.setScene(scene);
			primaryStage.show();
			
			
			
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}