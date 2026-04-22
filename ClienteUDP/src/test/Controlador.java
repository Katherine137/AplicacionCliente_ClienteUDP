package test;

import entidades.Tarjeta;
import entidades.Usuario;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.util.ArrayList;

public class Controlador{
    //interfaz 1
    @FXML private TextField txtc;
    @FXML private Button btnB;
    @FXML private Button btnR;
    //interfaz 2
    @FXML private TextField txtN;   // nombre
    @FXML private TextField txtC;   // cedula
    @FXML private TextField txtCo;  // correo
    @FXML private TextField txtPr;  // preferencial
    @FXML private TextField txtT;
    @FXML private Button btnCu;
    //interfaz 3
    @FXML private Button btnRec;
    @FXML private Button btnPag;

    Usuario u = new Usuario();
    Tarjeta t = new Tarjeta();


    @FXML
    public void buscar() throws IOException {

        String cI = txtc.getText();

        if (cI.equals(u.Cedula())) {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("Aplicacion3.fxml"));
            Scene scene = new Scene(loader.load());

            Controler3 controller = loader.getController();

            controller.usuario(u, t);

            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();

        } else {
            System.out.println("Cédula incorrecta");
        }
    }

    @FXML
    public void registrar() throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/Aplicacion2.fxml"));
        Scene scene = new Scene(loader.load());

        Controler2 controller = loader.getController();

        controller.guardarUsuario();

        Stage stage = new Stage();
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void limpiar() {
        txtN.clear();
        txtC.clear();
        txtCo.clear();
        txtPr.clear();
        txtT.clear();
    }

}
