package test;

import entidades.Usuario;
import entidades.Tarjeta;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class Controler3 {

    @FXML private Label lblU;
    @FXML private Label lblP;

    public void usuario(Usuario u, Tarjeta t) {
        lblU.setText("Cedula: " + u.Cedula() + "\n" +
                "Nombre: " + u.Nombre() + "\n" +
                "Correo: " + u.Correo() + "\n" +
                "Preferencial: " + u.Preferencial() + "\n" +
                "Telefono: " + u.Telefono());

        lblP.setText("Saldo: " + t.Saldo() + " USD");
    }
}