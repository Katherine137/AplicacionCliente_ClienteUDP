package entidades;

public class Tarjeta {

    private Usuario usuarioAsignado;

    private double saldo;

    private static final double PASAJE_NORMAL = 0.30;
    private static final double PASAJE_PREFERENCIAL = 0.15;

    public void tarjeta() {
        this.saldo = 0;
    }

    public void asignarTarjeta(Usuario usuario) {
        if (usuario != null) {
            this.usuarioAsignado = usuario;
        }
    }

    public void cargarSaldo(double saldo) {
        if (saldo > 0) {
            this.saldo += saldo;
        }
    }

    public boolean pagarPasaje() {
        if (usuarioAsignado == null) {
            return false;
        }

        double valorPasaje;

        if (usuarioAsignado.Preferencial()) {
            valorPasaje = PASAJE_PREFERENCIAL;
        } else {
            valorPasaje = PASAJE_NORMAL;
        }

        if (saldo >= valorPasaje) {
            saldo -= valorPasaje;
            return true;
        } else {
            return false;
        }
    }

    public Usuario UsuarioAsignado() {
        return usuarioAsignado;
    }

    public double Saldo() {
        return saldo;
    }
}
