package U2_Multihilo.examenes.examen_26_27.resolucion_clase.ej1_bicicletas;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Bicicleta {
  private static AtomicInteger contadorId = new AtomicInteger(0);
  private int id;
  private int idMontador;
  private List<Pieza> piezas;

  public Bicicleta(int idMontador, List<Pieza> piezas) {
    this.id = contadorId.incrementAndGet();
    this.idMontador = idMontador;
    this.piezas = piezas;
  }

  public int getId() {
    return id;
  }


  @Override
  public String toString() {
    return "Bicicleta{" +
            "id=" + id +
            ", idMontador=" + idMontador +
            '}';
  }
}
