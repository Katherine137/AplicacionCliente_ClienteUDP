package test;

import entidades.Cliente;
import entidades.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class Controler2 {
    @FXML private TextField txtN;   // nombre
    @FXML private TextField txtC;   // cedula
    @FXML private TextField txtCo;  // correo
    @FXML private TextField txtPr;  // preferencial
    @FXML private TextField txtT;   // telefono

    Cliente cliente = new Cliente();

    public Controler2(TextField txtN, TextField txtC, TextField txtCo, TextField txtPr, TextField txtT) {
        this.txtN = txtN;
        this.txtC = txtC;
        this.txtCo = txtCo;
        this.txtPr = txtPr;
        this.txtT = txtT;
    }

    @FXML
    public void guardarUsuario() throws Exception {

        String nombre = txtN.getText();
        String cedula = txtC.getText();
        String correo = txtCo.getText();
        String telefono = txtT.getText();

        boolean preferencial = txtPr.getText().equalsIgnoreCase("si");


        Usuario u = new Usuario();
        String r = u.usuario(cedula, correo, telefono, nombre, preferencial);

        cliente.enviar(r);
        System.out.println("Usuario registrado correctamente");

        limpiar();
    }

    public void limpiar() {
        txtN.clear();
        txtC.clear();
        txtCo.clear();
        txtPr.clear();
        txtT.clear();
    }
}

