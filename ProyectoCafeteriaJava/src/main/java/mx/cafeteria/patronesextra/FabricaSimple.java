package mx.cafeteria.patronesextra;
/** Simple Factory: concentra la selección del producto en un solo método. */
public class FabricaSimple {
    public static String crear(String tipo) {
        if (tipo == null) return null;
        switch (tipo.toLowerCase()) {
            case "americano": return "Café americano - $28";
            case "capuchino": return "Capuchino - $42";
            case "chocolate": return "Chocolate caliente - $38";
            default: return null;
        }
    }
    private FabricaSimple() {}
}