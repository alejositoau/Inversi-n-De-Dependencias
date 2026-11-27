package Registro;

public class ServicioRegistro {
    private final RepositorioArchivo repositorio = new RepositorioArchivo();
    private final NotificadorCorreo notificador = new NotificadorCorreo();

    public void registrar(Aprendiz aprendiz) {
        if (repositorio.existe(aprendiz.getDocumento())) {
            throw new IllegalArgumentException("Ya existe un aprendiz con el documento " + aprendiz.getDocumento());
        }
        repositorio.guardar(aprendiz);
        notificador.enviarCorreo(aprendiz.getCorreo(), "Bienvenido al programa ADSO, " + aprendiz.getNombre());
    }
}
