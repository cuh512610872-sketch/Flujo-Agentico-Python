package mx.cafeteria.patronesextra;

import mx.cafeteria.factorymethod.Bebida;
import mx.cafeteria.factorymethod.CafeAmericano;
import mx.cafeteria.factorymethod.Capuchino;
import mx.cafeteria.factorymethod.ChocolateCaliente;

/** Simple Factory: concentra la selección del producto en un solo método. */
public class FabricaSimple {
    public static Bebida crear(String tipo) {
        if (tipo == null) return null;
        switch (tipo.toLowerCase()) {
            case "americano": return new CafeAmericano();
            case "capuchino": return new Capuchino();
            case "chocolate": return new ChocolateCaliente();
            default: return null;
        }
    }
    private FabricaSimple() {}
}
