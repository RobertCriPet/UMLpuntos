public class Linea {
    private int id;
    private Punto punto1;
    private Punto punto2;

    public Linea(int id, Punto punto1, Punto punto2) {
        this.id = id;
        this.punto1 = punto1;
        this.punto2 = punto2;
    }

    public Linea(int id, Punto[] puntos) {
        if (puntos == null || puntos.length != 2) {
            throw new IllegalArgumentException("La linea debe contener exactamente 2 puntos.");
        }
        this.id = id;
        this.punto1 = puntos[0];
        this.punto2 = puntos[1];
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Punto getPunto1() {
        return punto1;
    }

    public void setPunto1(Punto punto1) {
        this.punto1 = punto1;
    }

    public Punto getPunto2() {
        return punto2;
    }

    public void setPunto2(Punto punto2) {
        this.punto2 = punto2;
    }

    @Override
    public String toString() {
        return "Linea[id=" + id + ", punto1=" + punto1 + ", punto2=" + punto2 + "]";
    }

    public void imprimir(){
        System.out.println(this);
    }
}
