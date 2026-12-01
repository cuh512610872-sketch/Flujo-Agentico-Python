package mx.cafeteria.abstractfactory;
/** Clase del módulo abstractfactory; implementa una parte del sistema de cafetería. */
public class FabricaDesayuno implements FabricaCombo {
 public BebidaCombo crearBebida(){return new CafeDesayuno();}
 public AlimentoCombo crearAlimento(){return new SandwichDesayuno();}
}
