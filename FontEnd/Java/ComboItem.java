package bobds;

public class ComboItem {
    private int id;
    private String label;

    public ComboItem(int id, String label) {
        this.id = id;
        this.label = label;
    }

    public int getId() {
        return id;
    }
    
    public String getNombre() {
        return label;
    }
    //guarda los datos para luego mostrarlos
    @Override
    public String toString() {
        return label;
    }
}