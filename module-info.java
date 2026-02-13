module MancerDemo {
	requires javafx.controls;
	requires javafx.fxml;
	requires javafx.graphics;
	requires java.sql;
	
	opens Database to javafx.fxml;
	
	opens application to javafx.graphics, javafx.fxml;
	
	opens application.fxml to javafx.fxml;
	
	opens Controllers to javafx.fxml;
	
	exports application;
}
