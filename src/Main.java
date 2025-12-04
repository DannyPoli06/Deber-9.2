public class Main {

    public static void main(String[] args) {

        System.out.println("=== SISTEMA DE AUTENTICACIÓN ===\n");

        // AUTENTICACIÓN BÁSICA
        System.out.println("--- Autenticación Básica ---");

        AutenticacionBasica basica = new AutenticacionBasica("admin", "admin123", false);

        System.out.println("Usuario: admin / Password: admin123");
        if (basica.autenticar("admin", "admin123")) {
            System.out.println("✓ Autenticación exitosa");
        } else {
            System.out.println("✗ Autenticación fallida");
        }

        System.out.println("Usuario: admin / Password: pass");
        if (basica.autenticar("admin", "pass")) {
            System.out.println("✓ Autenticación exitosa");
        } else {
            System.out.println("✗ Autenticación fallida");
        }

        //  AUTENTICACIÓN OTP
        System.out.println("\n--- Autenticación OTP ---");

        AutenticacionOTP otp = new AutenticacionOTP("juan.gonzalez", "456");

        System.out.println("Usuario: juan.gonzalez / Password: 456");

        if (otp.autenticar("juan.gonzalez", "456")) {
            String codigo = otp.generarCodigoVerificacion();
            System.out.println("Código OTP generado: " + codigo);
            System.out.println("Código enviado por SMS");
            System.out.println("Ingresando código: " + codigo);

            if (otp.verificarCodigo(codigo)) {
                System.out.println("✓ Código verificado correctamente");
                System.out.println("✓ Autenticación OTP exitosa");
            } else {
                System.out.println("✗ Código incorrecto");
            }
        }

        //  AUTENTICACIÓN BIOMÉTRICA
        System.out.println("\n--- Autenticación Biométrica ---");

        AutenticacionBiometrica bio = new AutenticacionBiometrica("daniela.diaz", "HUELLA", "CARA");

        System.out.println("Usuario: maria.lopez");
        System.out.println("Escaneando huella dactilar...");

        if (bio.autenticar("daniela.diaz", "HUELLA")) {
            System.out.println("✓ Huella verificada - Confianza: ALTA");
            System.out.println("✓ Autenticación biométrica exitosa");
        } else {
            System.out.println("✗ Fallo biométrico");
        }

        // HISTORIAL
        System.out.println("\n--- Historial de Usuario: admin ---");
        for (String registro : basica.obtenerHistorial("admin")) {
            System.out.println(registro);
        }

        // ===================== PRUEBA DE BLOQUEO =====================
        System.out.println("\n--- Prueba de Bloqueo ---");

        AutenticacionBasica bloqueo = new AutenticacionBasica("root", "1234", false);

        for (int i = 1; i <= 3; i++) {
            boolean resultado = bloqueo.autenticar("root", "malaclave");
            System.out.print("Intento " + i + ": ");

            if (!resultado) {
                System.out.println("✗ Fallido - Intentos restantes: " + (3 - i));
            }
        }

        System.out.println("CUENTA BLOQUEADA - Contacte al administrador");
    }
}
