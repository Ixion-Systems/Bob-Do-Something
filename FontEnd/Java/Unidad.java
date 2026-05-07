package bobds;

import java.util.List;

public class Unidad {
    private String nombre;
    private String idStr;
    private String descripcion;

    public Unidad(String nombre, String idStr, String descripcion) {
        this.nombre = nombre;
        this.idStr = idStr;
        this.descripcion = descripcion;
    }

    // Validación
    public boolean validarDatos() {
        if (nombre.isEmpty() || idStr.isEmpty() || descripcion.isEmpty()) return false;
        try {
            Integer.parseInt(idStr);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public boolean guardar(String usuarioActual) {
        if (!validarDatos()) {
            return false;
        }

        RegistroUnidad registro = new RegistroUnidad();
        
        return registro.guardarDatosUnidad(
                this.idStr, 
                usuarioActual, 
                this.nombre,
                this.descripcion
        );
    }
    
    public static List<UnidadTupla> obtenerTodas(String nombreUsuario) {
        RegistroUnidad registro = new RegistroUnidad();
        return registro.obtenerUnidades(nombreUsuario);
    }
    
    public static List<String> traerInfoUnidad (String id, String nombre){
        RegistroUnidad registro = new RegistroUnidad();
        return registro.infoUnidad(id, nombre) ;
    }
    
    public static boolean eliminarUnidad(String nombreU, String nombreUs){
        RegistroUnidad registro = new RegistroUnidad();
        return registro.borrarUnidad(nombreU, nombreUs);
    }
    
    public static String validarDatos(String nombre, String descripcion) {
        if (nombre.trim().isEmpty() || descripcion.trim().isEmpty()) {
            return "Todos los campos son obligatorios.";
        }
        // Validar longitudes
        if (nombre.length() > 50) {
            return "El nombre es muy largo (máximo 50 caracteres).";
        }
        if (descripcion.length() > 200) {
            return "La descripción es muy larga (máximo 200 caracteres).";
        }
        return "OK";
    }
    
    public static String validarEdicion(String nuevoNombre, String nuevaDesc, String originalNombre, String originalDesc) {
        //Verificar vacíos
        if (nuevoNombre.trim().isEmpty() || nuevaDesc.trim().isEmpty()) {
            return "ERROR: Los campos no pueden estar vacíos.";
        }

        //Verificar si hay cambios
        if (nuevoNombre.equals(originalNombre) && nuevaDesc.equals(originalDesc)) {
            return "ERROR: No has realizado ningún cambio.";
        }

        //Validar longitud
        if (nuevoNombre.length() > 50) {
            return "ERROR: El nombre es muy largo (máx 50).";
        }
        if (nuevaDesc.length() > 200) {
            return "ERROR: La descripción es muy larga (máx 200).";
        }

        return "OK";
    }
    
    public static String ingresoDatosUnidad(String nombreU, String Desc, String NombreUs, String Id){
        RegistroUnidad registro = new RegistroUnidad();
        return registro.actualizarDatosUnidad(nombreU, Desc, NombreUs, Id);
    }
}