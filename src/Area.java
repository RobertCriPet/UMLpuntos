public class Area {
    private int id;
    private Punto punto1;
    private Punto punto2;
    private Punto punto3;

    public Area(int id, Punto punto1, Punto punto2, Punto punto3) {
        this.id = id;
        this.punto1 = punto1;
        this.punto2 = punto2;
        this.punto3 = punto3;
    }

    public Area(int id, Punto[] puntos) {
        if (puntos == null || puntos.length != 3) {
            throw new IllegalArgumentException("El area debe contener exactamente 3 puntos.");
        }
        this.id = id;
        this.punto1 = puntos[0];
        this.punto2 = puntos[1];
        this.punto3 = puntos[2];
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

    public Punto getPunto3() {
        return punto3;
    }

    public void setPunto3(Punto punto3) {
        this.punto3 = punto3;
    }

    @Override
    public String toString() {
        return "Area[id=" + id + ", punto1=" + punto1 + ", punto2=" + punto2 + ", punto3=" + punto3 + "]";
    }

    public void imprimir(){
        System.out.println(this);
    }
}
