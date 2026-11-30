package mx.cafeteria.abstractfactory;
public class FabricaMerienda implements FabricaCombo {
 public BebidaCombo crearBebida(){return new TeMerienda();}
 public AlimentoCombo crearAlimento(){return new GalletasMerienda();}
}
