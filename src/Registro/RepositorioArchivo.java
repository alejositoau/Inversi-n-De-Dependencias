package Registro;

public class RepositorioArchivo {
    private final Map<String, Aprendiz> datos = new HashMap<>();   // simula un archivo

    public boolean existe(String documento) {
        return datos.containsKey(documento);
    }

    public void guardar(Aprendiz aprendiz) {
        System.out.println("Escribiendo en aprendices.txt: " + aprendiz.getDocumento());
        datos.put(aprendiz.getDocumento(), aprendiz);
    }

}
