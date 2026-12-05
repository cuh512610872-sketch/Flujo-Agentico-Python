package mx.cafeteria;
import mx.cafeteria.singleton.ConfiguracionCafeteria;
import mx.cafeteria.agente.AgenteCasosDeUso;
import mx.cafeteria.factorymethod.*;
import mx.cafeteria.abstractfactory.*;
import mx.cafeteria.builder.*;
import mx.cafeteria.prototype.*;
import mx.cafeteria.patronesextra.*;
/** Pruebas sencillas de los doce patrones y de la coordinación del agente. */
public class PruebasProyecto {
    public static void main(String[] args) {
        ConfiguracionCafeteria configuracion = ConfiguracionCafeteria.getInstancia();
        comprobar(configuracion == ConfiguracionCafeteria.getInstancia(),
                "Singleton: reutiliza la misma instancia");
        comprobar("Cafetería Java".equals(configuracion.getNombre())
                        && configuracion.getImpuesto() == 0.16,
                "Singleton: conserva la configuración única");
        comprobar(new FabricaAmericano().crearBebida() instanceof CafeAmericano, "Factory Method");
        comprobar(new FabricaDesayuno().crearAlimento().descripcion().equals("Sándwich de jamón"), "Abstract Factory");
        BebidaPersonalizada bebida = new ConstructorBebida().tipo("Latte").tamano("Grande").leche("Avena").extra("Vainilla").construir();
        comprobar(bebida.toString().contains("Latte") && bebida.toString().contains("Avena"), "Builder: primera configuración válida");
        BebidaPersonalizada segundaBebida = new ConstructorBebida().tipo("Capuchino").tamano("Chico").leche("Entera").construir();
        comprobar(segundaBebida.toString().contains("Capuchino") && segundaBebida.toString().contains("Sin extra"),
                "Builder: segunda configuración válida");
        boolean configuracionInvalida = false;
        try {
            new ConstructorBebida().tipo("Latte").construir();
        } catch (IllegalStateException e) {
            configuracionInvalida = true;
        }
        comprobar(configuracionInvalida, "Builder: rechaza configuración incompleta");
        ProductoMenu original = new ProductoMenu("Muffin", 28);
        ProductoMenu copia = (ProductoMenu) original.copiar();
        copia.cambiarNombre("Muffin especial");
        comprobar(original.getNombre().equals("Muffin") && copia.getNombre().equals("Muffin especial"), "Prototype: copia independiente");

        // Dependency Injection: el gestor puede recibir distintas implementaciones.
        GestorPedidos gestorConsola = new GestorPedidos(new ServicioConsola());
        gestorConsola.confirmar("Café americano");
        ServicioRegistro servicioRegistro = new ServicioRegistro();
        GestorPedidos gestorRegistro = new GestorPedidos(servicioRegistro);
        gestorRegistro.confirmar("Capuchino");
        comprobar("Pedido confirmado: Capuchino".equals(servicioRegistro.getUltimoMensaje()),
                "Dependency Injection: implementación intercambiable");

        comprobar(FabricaEstatica.crearCafeDelDia().contains("Café"), "Static Factory Method: café del día");
        comprobar(FabricaEstatica.crearTeDelDia().contains("Té"), "Static Factory Method: té del día");
        comprobar("Café americano".equals(FabricaSimple.crear("americano").getNombre()), "Simple Factory: americano");
        comprobar("Capuchino".equals(FabricaSimple.crear("capuchino").getNombre()), "Simple Factory: capuchino");
        comprobar("Chocolate caliente".equals(FabricaSimple.crear("chocolate").getNombre()), "Simple Factory: chocolate");
        comprobar(FabricaSimple.crear("inexistente") == null, "Simple Factory: opción no reconocida");
        comprobar(FabricaSimple.crear(null) == null, "Simple Factory: entrada nula");
        PiscinaPases piscina = new PiscinaPases(2);
        PasePedido pase = piscina.obtener(7);
        comprobar(pase != null && pase.estaOcupado(), "Object Pool: asignación");
        piscina.liberar(pase);
        comprobar(!pase.estaOcupado(), "Object Pool: liberación");
        PasePedido paseReutilizado = piscina.obtener(8);
        comprobar(paseReutilizado == pase && paseReutilizado.getNumero() == 8,
                "Object Pool: reutilización del mismo objeto");
        PasePedido segundoPase = piscina.obtener(9);
        comprobar(segundoPase != null && piscina.obtener(10) == null,
                "Object Pool: piscina agotada");
        comprobar(piscina.obtener(11) == null, "Object Pool: no entrega pases al agotarse");
        boolean cantidadNegativaRechazada = false;
        try {
            new PiscinaPases(-1);
        } catch (IllegalArgumentException e) {
            cantidadNegativaRechazada = true;
        }
        comprobar(cantidadNegativaRechazada, "Object Pool: rechaza cantidad negativa");
        CatalogoProductos catalogo = new CatalogoProductos();
        comprobar(!catalogo.estaCargado(), "Lazy Initialization: no carga antes de solicitarse");
        java.util.List<String> productosCargados = catalogo.obtenerProductos();
        comprobar(productosCargados.size() == 4 && catalogo.estaCargado(),
                "Lazy Initialization: carga en la primera solicitud");
        comprobar(productosCargados == catalogo.obtenerProductos(),
                "Lazy Initialization: reutiliza la misma lista");
        CajaSucursal cajaCentro = CajaSucursal.obtener("Centro");
        CajaSucursal cajaNorte = CajaSucursal.obtener("Norte");
        comprobar(cajaCentro == CajaSucursal.obtener("Centro"),
                "Multiton: reutiliza la instancia de la misma sucursal");
        comprobar(cajaNorte != cajaCentro,
                "Multiton: crea una instancia para otra sucursal");
        comprobar("Centro".equals(cajaCentro.getSucursal())
                        && "Norte".equals(cajaNorte.getSucursal()),
                "Multiton: conserva el nombre de cada sucursal");
        boolean rechazoNulo = false;
        try {
            CajaSucursal.obtener(null);
        } catch (IllegalArgumentException e) {
            rechazoNulo = true;
        }
        comprobar(rechazoNulo, "Multiton: rechaza clave nula");
        boolean rechazoVacio = false;
        try {
            CajaSucursal.obtener("");
        } catch (IllegalArgumentException e) {
            rechazoVacio = true;
        }
        comprobar(rechazoVacio, "Multiton: rechaza clave vacía");
        ServicioNotificaciones servicioPrueba = mensaje -> {};
        LocalizadorServicios.registrar("notificaciones", servicioPrueba);
        comprobar(LocalizadorServicios.obtener("notificaciones") == servicioPrueba,
                "Service Locator: recuperar servicio por clave");
        boolean servicioNoRegistrado = false;
        try {
            LocalizadorServicios.obtener("servicio-inexistente");
        } catch (IllegalStateException e) {
            servicioNoRegistrado = true;
        }
        comprobar(servicioNoRegistrado, "Service Locator: clave inexistente");
        AgenteCasosDeUso agente = new AgenteCasosDeUso();
        comprobar("Capuchino".equals(agente.nombreBebida("2")), "Agente: selección de bebida");
        comprobar(agente.resumenConfiguracion().contains("16.0%"), "Agente: configuración");
        System.out.println("Todas las pruebas finalizaron correctamente.");
    }
    private static void comprobar(boolean correcto, String nombre) {
        if (!correcto) throw new AssertionError("Falló: " + nombre);
        System.out.println("[OK] " + nombre);
    }
}