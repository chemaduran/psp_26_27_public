package U2_Multihilo.examenes.examen_26_27.resolucion_clase.ej1_bicicletas;

import java.util.concurrent.atomic.AtomicInteger;

public class Pieza {
  private int id;
  private TipoPieza tipoPieza;
  private int peso;


  private int idFabricante;
  private static AtomicInteger contadorId = new AtomicInteger(0);

  public Pieza(TipoPieza tipoPieza, int idFabricante) {
    this.id = contadorId.incrementAndGet();
    this.tipoPieza = tipoPieza;
    this.idFabricante = idFabricante;

    if (tipoPieza == TipoPieza.CUADRO) {
      peso = (int) (Math.random() * (2600 - 1800 + 1)) + 1800;
    } else if (tipoPieza == TipoPieza.RUEDA) {
      peso = (int) (Math.random() * (1100 - 700 + 1)) + 700;
    }

  }

  public int getId() {
    return id;
  }

  public int getIdFabricante() {
    return idFabricante;
  }



  public TipoPieza getTipoPieza() {
    return tipoPieza;
  }


  @Override
  public String toString() {
    return "Pieza{" +
            "id=" + id + " " +
            "tipo=" + tipoPieza + " " +
            "peso=" + peso +
            "idFab=" + idFabricante +
            '}';
  }
}
