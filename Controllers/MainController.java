package Controllers;

import javafx.fxml.FXML;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import java.io.IOException;

public class MainController {

    @FXML
    private BorderPane mainContentHost;
    
    @FXML
    private CheckBox selectAllDevices;
    
    @FXML
    private VBox deviceListContainer;
    
    @FXML
    private void handleNext(ActionEvent event) {
    	// Redirects to Devices-Screen
    	loadCenterContent(event, "/application/fxml/Devices-Screen.fxml");
    }
    
    @FXML
    private void handleNextToStatus(ActionEvent event) {
    	// Navigates to Installation-Status Screen
    	loadCenterContent(event, "/application/fxml/Status-Screen.fxml");
    }
    
    @FXML
    private void handleBackNavigation(ActionEvent event) {
    	// goes back to Home-Screen
    	loadCenterContent(event, "/application/fxml/Home-Screen.fxml");
    }
    
    @FXML
    private void handleSelectAll(ActionEvent event) {
    	if(selectAllDevices != null && deviceListContainer != null) {
			boolean isSelected = selectAllDevices.isSelected();
			            
			            // Loop through all children of the VBox
            for (Node node : deviceListContainer.getChildren()) {
            	if (node instanceof CheckBox) {
            		((CheckBox) node).setSelected(isSelected);
			    }
			}
    	}
    }
    
    
    private void loadCenterContent(ActionEvent event, String fxmlPath) {
    	try {
    		FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
    		Parent nextScreen = loader.load();
    		
    		if(mainContentHost == null) {
    			Node source = (Node) event.getSource();
    			mainContentHost = (BorderPane) source.getScene().lookup("#mainContentHost");
    			
    		}
    		
    		if(mainContentHost != null) {
    			mainContentHost.setCenter(nextScreen);
    		} else {
    			System.err.println("Critical Error: Could not find mainContentHost");
    		}
    	} catch (IOException e) {
    		System.err.println("Could not load FXML at: " + fxmlPath);
    		e.printStackTrace();
    	}
    }

}