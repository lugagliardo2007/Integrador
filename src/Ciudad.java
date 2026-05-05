import java.util.ArrayList;
public class Ciudad {
    public String nombre;
    public Alcalde alcalde;
    public ArrayList<Edificio> edificiosComprados = new ArrayList<>();

    public Ciudad(String nombre, Alcalde alcalde) {
        this.nombre = nombre;
        this.alcalde = alcalde;
    }


    public boolean yaTieneTipo(String tipo) {
        if (tipo.equals("Maravilla")) return false;
        for (Edificio e : edificiosComprados) {
            if (e.tipo.equals(tipo)) return true;
        }
        return false;
    }

    public void comprarEdificio(Edificio e) {
        if (alcalde.dinero >= e.precio) {
            alcalde.dinero -= e.precio;
            edificiosComprados.add(e);
            System.out.println("Compraste" + e.nombre );
        } else {
            System.out.println("No tenes plata, pobre");
        }
    }
}
