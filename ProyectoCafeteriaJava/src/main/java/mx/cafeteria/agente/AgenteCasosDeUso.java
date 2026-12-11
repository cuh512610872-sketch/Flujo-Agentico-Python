package mx.cafeteria.agente;
import mx.cafeteria.factorymethod.*;
import mx.cafeteria.abstractfactory.*;
import mx.cafeteria.builder.*;
import mx.cafeteria.prototype.*;
import mx.cafeteria.patronesextra.*;
import mx.cafeteria.apartadosglobales.CasosUsoNuevos;
/** Coordina los casos de uso del proyecto global. */
public class AgenteCasosDeUso {
    private final PiscinaPases piscina = new PiscinaPases(2);
    private final CatalogoProductos catalogo = new CatalogoProductos();
    public void ejecutar(String opcion) {
        switch (opcion) {
            case "1": crearBebida(new FabricaAmericano()); break;
            case "2": crearBebida(new FabricaCapuchino()); break;
            case "3": crearBebida(new FabricaChocolate()); break;
            case "4": crearCombo(new FabricaDesayuno(), "desayuno"); break;
            case "5": crearCombo(new FabricaMerienda(), "merienda"); break;
            case "6": personalizar(); break;
            case "7": copiarProducto(); break;
            case "8": new GestorPedidos(new ServicioConsola()).confirmar("Capuchino"); break;
            case "9": System.out.println(FabricaEstatica.crearCafeDelDia()); break;
            case "15": System.out.println(FabricaEstatica.crearTeDelDia()); break;
            case "10": mostrarProductoSimple(FabricaSimple.crear("americano")); break;
            case "11": administrarPase(); break;
            case "12": System.out.println("Catálogo: " + catalogo.obtenerProductos()); break;
            case "13": System.out.println("Caja activa: " + CajaSucursal.obtener("Centro").getSucursal()); break;
            case "14": LocalizadorServicios.registrar("notificaciones", new ServicioConsola()); LocalizadorServicios.obtener("notificaciones").enviar("Servicio localizado correctamente"); break;
            case "16": CasosUsoNuevos.demostrarDTO(); break;
            case "17": CasosUsoNuevos.demostrarRemoteFacade(); break;
            case "18": CasosUsoNuevos.demostrarFacade(); break;
            case "19": CasosUsoNuevos.demostrarProxy(); break;
            case "20": CasosUsoNuevos.demostrarBridge(); break;
            case "21": CasosUsoNuevos.demostrarFlyweight(); break;
            case "22": CasosUsoNuevos.demostrarAdapter(); break;
            case "23": CasosUsoNuevos.demostrarComposite(); break;
            case "24": CasosUsoNuevos.demostrarDecorator(); break;
            case "25": CasosUsoNuevos.demostrarBusinessDelegate(); break;
            case "26": CasosUsoNuevos.demostrarExtensionObject(); break;
            case "27": CasosUsoNuevos.demostrarRoleObject(); break;
            default: System.out.println("Opción no válida.");
        }
    }
    private void mostrarProductoSimple(Bebida bebida) { System.out.println("Producto: " + bebida.getNombre() + " - $" + bebida.getPrecio()); }
    private void crearBebida(CreadorBebidas fabrica) { Bebida b = fabrica.crearBebida(); b.preparar(); System.out.println(b.getNombre() + " - $" + b.getPrecio()); }
    private void crearCombo(FabricaCombo fabrica, String nombre) { System.out.println("Combo " + nombre + ": " + fabrica.crearBebida().descripcion() + " + " + fabrica.crearAlimento().descripcion()); }
    private void personalizar() { BebidaPersonalizada b = new ConstructorBebida().tipo("Latte").tamano("Grande").leche("Deslactosada").extra("Vainilla").construir(); System.out.println("Bebida personalizada: " + b); }
    private void copiarProducto() { ProductoMenu original = new ProductoMenu("Muffin", 28); ProductoMenu copia = (ProductoMenu) original.copiar(); copia.cambiarNombre("Muffin de chocolate"); copia.cambiarPrecio(32); System.out.println("Original: " + original); System.out.println("Copia: " + copia); }
    private void administrarPase() { PasePedido pase = piscina.obtener(101); if (pase == null) { System.out.println("No hay pases disponibles."); return; } System.out.println("Pase asignado al pedido " + pase.getNumero()); piscina.liberar(pase); System.out.println("Pase liberado para reutilizarse."); }
    public String nombreBebida(String opcion) {
        if ("1".equals(opcion)) return new FabricaAmericano().crearBebida().getNombre();
        if ("2".equals(opcion)) return new FabricaCapuchino().crearBebida().getNombre();
        if ("3".equals(opcion)) return new FabricaChocolate().crearBebida().getNombre();
        return null;
    }
    public String resumenConfiguracion() { mx.cafeteria.singleton.ConfiguracionCafeteria c = mx.cafeteria.singleton.ConfiguracionCafeteria.getInstancia(); return c.getNombre() + " - " + (c.getImpuesto() * 100) + "%"; }
}