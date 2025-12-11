//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      Punto punto1= new Punto(1,-2,7);
      Punto punto2= new Punto(2,13,2);
      Punto punto3= new Punto(3,1,1);
      Linea linea = new Linea(4, punto1,punto2);
      Area area = new Area(5,punto1,punto2,punto3);

      punto1.imprimir();
      punto2.imprimir();
      punto3.imprimir();
      linea.imprimir();
      area.imprimir();

      Punto [] puntosLinea= {punto1,punto3};
      Punto [] puntosArea= {punto1,punto3,punto2};
      Linea linea2 = new Linea(4,puntosLinea);
      Area area2 = new Area(5,puntosArea);

      linea2.imprimir();
      area2.imprimir();

  }
}