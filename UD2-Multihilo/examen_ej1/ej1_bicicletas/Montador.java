package U2_Multihilo.examenes.examen_26_27.resolucion_clase.ej1_bicicletas;

import java.util.ArrayList;
import java.util.List;

public class Montador extends Thread {
  private int id;
  private static int contadorId = 1;
  private Almacen almacen;
  private final int TIEMPO_MONTAR = 4000;
  private List<Bicicleta> bicisMontadas = new ArrayList<>();

  public Montador(Almacen almacen) {
    this.id = contadorId++;
    this.almacen = almacen;
  }


  @Override
  public void run() {

    while (almacen.getbicicletasAConstruir() > 0) {
      try {
        List<Pieza> piezasBici = almacen.obtenerPiezas();
        Bicicleta bici = new Bicicleta(id, piezasBici);
        System.out.println("Montador id=" + id + " montando la bici id=" + bici.getId());
        Thread.sleep(TIEMPO_MONTAR);
        bicisMontadas.add(bici);
        System.out.println("Montador id=" + id + " ha terminado de montar la bici id=" + bici.getId());
      } catch (InterruptedException e) {
        throw new RuntimeException(e);
      }
    }
    System.out.println("Montador id=" + id + " ha terminado");
    System.out.println("Lista de bicis montadas + " + bicisMontadas);
  }
}
