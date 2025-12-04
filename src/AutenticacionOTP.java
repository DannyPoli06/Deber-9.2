import java.util.ArrayList;
import java.util.List;

public class AutenticacionOTP implements Autenticable, Multifactor, Auditable {

    private String usuario;
    private String password;
    private String codigoOTP;
    private int intentosRestantes ;
    private boolean sesionActiva;
    private List<String> historialOTP;

    public AutenticacionOTP(String usuario, String password) {
        this.usuario = usuario;
        this.password = password;
        this.codigoOTP = codigoOTP;
        this.intentosRestantes = 3;
        this.sesionActiva = false;
        this.historialOTP = new ArrayList<>();
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCodigoOTP() {
        return codigoOTP;
    }

    public void setCodigoOTP(String codigoOTP) {
        this.codigoOTP = codigoOTP;
    }

    public int getIntentosRestantes() {
        return intentosRestantes;
    }

    public void setIntentosRestantes(int intentosRestantes) {
        this.intentosRestantes = intentosRestantes;
    }

    public boolean isSesionActiva() {
        return sesionActiva;
    }

    public void setSesionActiva(boolean sesionActiva) {
        this.sesionActiva = sesionActiva;
    }

    public List<String> getHistorialOTP() {
        return historialOTP;
    }

    public void setHistorialOTP(List<String> historialOTP) {
        this.historialOTP = historialOTP;
    }

    @Override
    public void registrarIntento(String usuario, boolean existoso) {

        if(existoso){
            historialOTP.add( "Intento exitoso del usuario: " + usuario );
        }else{
            historialOTP.add( "Intento fallido del usuario: " + usuario );
        }
    }

    @Override
    public List<String> obtenerHistorial(String usuario) {
        return historialOTP;
    }

    @Override
    public boolean autenticar(String usuario, String credencial) {

        if (this.usuario.equals(usuario) && this.password.equals(credencial)) {
            registrarIntento(usuario, true);
            return true; // pasa a la verificación del OTP
        } else {
            registrarIntento(usuario, false);
            return false;
        }

    }

    @Override
    public void cerrarSesion() {
        sesionActiva = false;

    }

    @Override
    public boolean sesionActiva() {
        return sesionActiva;
    }

    @Override
    public String generarCodigoVerificacion() {
        codigoOTP = String.format("%06d", (int)(Math.random() * 1000000));
        intentosRestantes = 3;
        System.out.println("Código OTP generado: " + codigoOTP);
        System.out.println("Código enviado por SMS");
        return codigoOTP;

    }

    @Override
    public boolean verificarCodigo(String codigo) {
        if(intentosRestantes <= 0) {
            System.out.println("✗ Sin intentos restantes");
            return false;
        }

        if (codigoOTP.equals(codigo)) {
            sesionActiva = true;
            intentosRestantes = 3; // se reinicia al tener éxito
            registrarIntento(usuario, true);
            return true;
        } else {
            intentosRestantes--;
            registrarIntento(usuario, false);
            return false;
        }
    }

    @Override
    public int intentosRestantes() {
        return intentosRestantes;
    }
}
