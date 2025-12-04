import java.util.List;

public interface Auditable {

    void registrarIntento(String usuario, boolean existoso);
    List<String> obtenerHistorial (String usuario);
}
