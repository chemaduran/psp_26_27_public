package U2_Multihilo.examenes.examen_26_27.resolucion_clase.ej1_bicicletas;

public class MainBicicletas {
  public static void main(String[] args) {
    Almacen almacen = new Almacen();

    Fabricante f1 = new Fabricante(almacen);
    Fabricante f2 = new Fabricante(almacen);
    Fabricante f3 = new Fabricante(almacen);

    Montador m1 = new Montador(almacen);
    Montador m2 = new Montador(almacen);

    f1.start();
    f2.start();
    f3.start();

    m1.start();
    m2.start();

    try {
      m1.join();
      f2.join();
      f3.join();
      m2.join();
      f1.join();
    } catch (InterruptedException e) {
      System.out.println("Error esperando a terminar los hilos");
    }





  }
}
