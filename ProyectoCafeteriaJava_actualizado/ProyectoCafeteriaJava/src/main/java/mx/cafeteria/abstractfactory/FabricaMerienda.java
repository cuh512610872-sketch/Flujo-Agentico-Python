package mx.cafeteria.abstractfactory;
/** Clase del módulo abstractfactory; implementa una parte del sistema de cafetería. */
public class FabricaMerienda implements FabricaCombo {
 public BebidaCombo crearBebida(){return new TeMerienda();}
 public AlimentoCombo crearAlimento(){return new GalletasMerienda();}
}
