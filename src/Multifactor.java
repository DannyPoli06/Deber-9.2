public interface Multifactor {

    String generarCodigoVerificacion();
    boolean verificarCodigo(String codigo);
    int intentosRestantes();

}
