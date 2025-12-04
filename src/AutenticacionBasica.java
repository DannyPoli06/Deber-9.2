import java.util.ArrayList;
import java.util.List;


public class AutenticacionBasica implements Autenticable, Auditable  {
    private String usuario;
    private String password;
    private boolean sesionActiva;
    private int intentosFallidos;
    private List<String> historial;

    public AutenticacionBasica(String usuario, String password,boolean sesionActiva) {
        this.usuario = usuario;
        this.password = password;
        this.sesionActiva = sesionActiva;
        this.intentosFallidos = 0;
        this.historial = new ArrayList<>();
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

    public boolean isSesionActiva() {
        return sesionActiva;
    }

    public void setSesionActiva(boolean sesionActiva) {
        this.sesionActiva = sesionActiva;
    }

    @Override
    public void registrarIntento(String usuario, boolean existoso) {
        if(existoso){
            historial.add( "Intento exitoso del usuario: " + usuario );
        }else{
            historial.add( "Intento fallido del usuario: " + usuario );
        }

    }

    @Override
    public List<String> obtenerHistorial(String usuario) {
        return historial;
    }

    @Override
    public boolean autenticar(String usuario, String credencial) {
        if(intentosFallidos >= 3){
            System.out.println("✗ Sin intentos restantes");
            return false;
        }

        if (this.usuario.equals(usuario) && this.password.equals(credencial)) {
            sesionActiva = true;
            intentosFallidos = 0; // se reinicia al tener éxito
            registrarIntento(usuario, true);
            return true;
        } else {
            intentosFallidos++;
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
}
