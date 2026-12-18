package U2_Multihilo.examenes.examen_26_27.resolucion_clase.ej1_bicicletas;

import java.util.ArrayList;
import java.util.List;

public class Almacen {
  private final int MAXIMO_CUADROS = 4;
  private final int MAXIMO_RUEDAS = 8;
  private int bicicletasAConstruir = 15;

  List<Pieza> listaCuadros = new ArrayList<>();
  List<Pieza> listaRuedas = new ArrayList<>();

  public synchronized void insertarPieza(Pieza p) throws InterruptedException {

    while ((p.getTipoPieza() == TipoPieza.CUADRO && listaCuadros.size() >= MAXIMO_CUADROS) ||
            (p.getTipoPieza() == TipoPieza.RUEDA && listaRuedas.size() >= MAXIMO_RUEDAS) ) {
      System.out.println("Fabricante id=" + p.getIdFabricante() + " esperando a que haya hueco");
      wait();
    }
    System.out.println("Fabricante id=" + p.getIdFabricante() + " insertando Pieza id=" + p.getId());

    if (p.getTipoPieza() == TipoPieza.CUADRO) {
      listaCuadros.add(p);
    } else if (p.getTipoPieza() == TipoPieza.RUEDA) {
      listaRuedas.add(p);
    }
    notifyAll();
  }

  public synchronized List<Pieza> obtenerPiezas() throws InterruptedException {
    List<Pieza> kitBici = new ArrayList<>();

    while (listaCuadros.size() < 1 && listaRuedas.size() < 2) {
      wait();
      System.out.println("Esperando a que haya piezas disponibles");
    }

    System.out.println("Recogiendo piezas para la bici");

    if (listaCuadros.size() >= 1 && listaRuedas.size() >= 2) {
      kitBici.add(listaCuadros.remove(0));
      kitBici.add(listaRuedas.remove(0));
      kitBici.add(listaRuedas.remove(0));
    }
    bicicletasAConstruir--;
    notifyAll();
    return kitBici;
  }

  public int getbicicletasAConstruir() {
    return bicicletasAConstruir;
  }

}
