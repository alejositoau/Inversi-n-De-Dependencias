package Registro;

public class NotificadorCorreo {
    public void enviarCorreo(String correo, String mensaje) {
        System.out.println("Conectando a smtp.sena.edu.co...");
        System.out.println("Correo a " + correo + ": " + mensaje);
    }

}