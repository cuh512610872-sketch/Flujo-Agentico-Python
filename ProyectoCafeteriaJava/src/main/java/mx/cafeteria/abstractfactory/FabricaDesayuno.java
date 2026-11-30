package mx.cafeteria.abstractfactory;
public class FabricaDesayuno implements FabricaCombo {
 public BebidaCombo crearBebida(){return new CafeDesayuno();}
 public AlimentoCombo crearAlimento(){return new SandwichDesayuno();}
}
