package bobds;

public class UnidadTupla {
    public final int id;
    public final String nombre;

    public UnidadTupla(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nombre;
    }
    
}