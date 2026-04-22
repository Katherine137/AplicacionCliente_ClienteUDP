package vista;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ventana extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("Aplicacion1.fxml"));
        Scene scene = new Scene(loader.load());

        stage.setTitle("Aplicacion cliente");
        stage.setScene(scene);
        stage.show();
    }
}
