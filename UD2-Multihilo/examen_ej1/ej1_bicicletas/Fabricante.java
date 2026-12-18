package U2_Multihilo.examenes.examen_26_27.resolucion_clase.ej1_bicicletas;

public class Fabricante extends Thread {
  private int id;
  private static int contadorId = 1;
  private TipoPieza tipoPieza;
  private int tiempoPorPieza;
  private final int PIEZAS_TOTALES = 15;
  private Almacen almacen;


  public Fabricante(Almacen almacen) {
    this.id = contadorId++;
    this.almacen = almacen;

    if (this.id == 1) {
      tipoPieza = TipoPieza.CUADRO;
      tiempoPorPieza = 2500;
    } else if (this.id == 2) {
      tipoPieza = TipoPieza.RUEDA;
      tiempoPorPieza = 1500;
    } else if (this.id == 3) {
      tipoPieza = TipoPieza.RUEDA;
      tiempoPorPieza = 2000;
    }
  }

  @Override
  public void run() {

    for (int i = 1; i <= PIEZAS_TOTALES ; i++) {
      try {
        Pieza p = new Pieza(tipoPieza, id);
        System.out.println("Fabricante id=" + id + " fabricando pieza id=" + p.getId());
        Thread.sleep(tiempoPorPieza);
        almacen.insertarPieza(p);

      } catch (InterruptedException e) {
        throw new RuntimeException(e);
      }
    }
    System.out.println("El fabricante id=" + id + " ha terminado");

  }

  @Override
  public String toString() {
    return "Fabricante{" +
            "id=" + id +
            '}';
  }
}
