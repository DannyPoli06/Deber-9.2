import java.util.ArrayList;
import java.util.List;

public class AutenticacionBiometrica implements Autenticable ,Auditable {

    private String usuario;
    private String huellaDactilar;
    private String reconocimientoFacial;
    private boolean sesionActiva;
    private List<String> historialBIO;

    public AutenticacionBiometrica(String usuario, String huellaDactilar, String reconocimientoFacial) {
        this.usuario = usuario;
        this.huellaDactilar = huellaDactilar;
        this.reconocimientoFacial = reconocimientoFacial;
        this.sesionActiva = false;
        this.historialBIO = new ArrayList<>();
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getHuellaDactilar() {
        return huellaDactilar;
    }

    public void setHuellaDactilar(String huellaDactilar) {
        this.huellaDactilar = huellaDactilar;
    }

    public String getReconocimientoFacial() {
        return reconocimientoFacial;
    }

    public void setReconocimientoFacial(String reconocimientoFacial) {
        this.reconocimientoFacial = reconocimientoFacial;
    }

    public boolean isSesionActiva() {
        return sesionActiva;
    }

    public void setSesionActiva(boolean sesionActiva) {
        this.sesionActiva = sesionActiva;
    }

    public List<String> getHistorial() {
        return historialBIO;
    }

    public void setHistorial(List<String> historial) {
        this.historialBIO = historial;
    }



    @Override
    public void registrarIntento(String usuario, boolean existoso) {

        if (existoso) {
            historialBIO.add("Intento exitoso del usuario: " + usuario);
        } else {
            historialBIO.add("Intento fallido del usuario: " + usuario);
        }
    }

    @Override
    public List<String> obtenerHistorial(String usuario) {
        return historialBIO;
    }

    @Override
    public boolean autenticar(String usuario, String credencial) {

        boolean huellaCorrecta = huellaDactilar.equals(credencial);
        boolean rostroCorrecto = reconocimientoFacial.equals(credencial);

        String nivelConfianza;

        if (huellaCorrecta && rostroCorrecto) {
            nivelConfianza = "ALTO";
            sesionActiva = true;
            registrarIntento(usuario, true);

        } else if (huellaCorrecta || rostroCorrecto) {
            nivelConfianza = "MEDIO";
            sesionActiva = true;
            registrarIntento(usuario, true);

        } else {
            nivelConfianza = "BAJO";
            sesionActiva = false;
            registrarIntento(usuario, false);
        }

        historialBIO.add("Usuario: " + usuario + " - Nivel de confianza: " + nivelConfianza);

        return sesionActiva;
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
