package bobds;

public class Usuario {
    private String nombre;
    private String password;

    public Usuario() {
    }

    public Usuario(String nombre, String password) {
        this.nombre = nombre;
        this.password = password;
    }

    public static String validarDatos(String user, String pass) {
        StringBuilder errores = new StringBuilder();

        //3-30 caracteres y alfanumérico
        if (user == null || !user.matches("^[a-zA-Z0-9]{3,30}$")) {
            errores.append("- El usuario debe tener entre 3 y 30 caracteres alfanuméricos.\n");
        }

        //3-12 caracteres, al menos una mayúscula, minúscula y número
        if (pass == null || !pass.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z0-9]{3,12}$")) {
            errores.append("- La contraseña debe tener entre 3 y 12 caracteres (incluyendo mayúscula, minúscula y número).");
        }

        // sin errores
        if (errores.length() == 0) {
            return "OK";
        } else {
            //error
            return errores.toString();
        }
    }
    
    public boolean DatosSesion(String nombreIngresado, String passwordIngresado) {
        RegistroUsuario net = new RegistroUsuario();
        boolean exito = net.Login(nombreIngresado, passwordIngresado);

        if (exito) {
            this.nombre = nombreIngresado;
            this.password = passwordIngresado;
        }
        return exito;
    }
    
    public void DatosRegistro(String nombre, String password){
        RegistroUsuario net = new RegistroUsuario();
        net.enviarRegistro(nombre, password);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}