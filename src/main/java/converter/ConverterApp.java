package converter;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ConverterApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                ConverterApp.class.getResource("/converter/view/ConverterView.fxml")
        );
        Parent root = loader.load();

        Scene scene = new Scene(root, 640, 430);

        primaryStage.setTitle("Time Converter MVC");
        primaryStage.setMinWidth(520);
        primaryStage.setMinHeight(380);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
