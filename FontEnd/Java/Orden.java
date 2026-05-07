package bobds;
import java.util.List;

public class Orden {
    private String idUnidad;
    private String nombre;
    private String anotaciones;
    private int id;

    public Orden(String idUnidad, String nombre, String anotaciones) {
        this.idUnidad = idUnidad;
        this.nombre = nombre;
        this.anotaciones = anotaciones;
    }
    
    public Orden(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public String getIdUnidad() { return idUnidad; }
    public String getNombre() { return nombre; }
    public String getAnotaciones() { return anotaciones; }
    public int getId() { return id; }
    
    public static List<Orden> obtenerHistorial(String nombreUnidad, String nombre) {
        return RegistroOrden.obtenerHistorial(nombreUnidad, nombre);
    }
    
    public String[] preRegistro(String nombreU) {

        String respuesta = RegistroOrden.registrar(this.idUnidad, this.nombre, this.anotaciones, nombreU);
        
        String[] partes = respuesta.split("\\*");
        System.out.println("respuesta: "+ respuesta + " | realidad:" + partes[0] + " | " + partes[1]);
        if (partes.length < 2) {
            return new String[]{"ERROR", respuesta};
        }

        return partes;
    }
    
    public static boolean eliminarOrden(String nombreU, String Orden, String nombreUs){
        return RegistroOrden.borrarOrden(nombreU, Orden, nombreUs);
    }
        
    public static String traerInfoOrden (String id, String nombre){
        RegistroOrden registro = new RegistroOrden();
        return registro.infoOrden(id, nombre) ;
    }
    
    public static String validarorden(String titulo, String anotaciones) {
    if (titulo.length() > 150) {
        return "El título es demasiado largo. Máximo 150 caracteres.";
    }
    if (anotaciones.length() > 250) {
        return "Las anotaciones son demasiado largas. Máximo 250 caracteres.";
    }
    return "OK";
}
}