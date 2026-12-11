package mx.cafeteria;
import mx.cafeteria.singleton.ConfiguracionCafeteria;
import mx.cafeteria.agente.AgenteCasosDeUso;
import mx.cafeteria.factorymethod.*;
import mx.cafeteria.abstractfactory.*;
import mx.cafeteria.builder.*;
import mx.cafeteria.prototype.*;
import mx.cafeteria.patronesextra.*;
import mx.cafeteria.apartadosglobales.CasosUsoNuevos;
import mx.cafeteria.dto.PedidoDTO;
/** Pruebas sencillas de los patrones anteriores y los doce nuevos casos de uso. */
public class PruebasProyecto {
    public static void main(String[] args) {
        ConfiguracionCafeteria configuracion = ConfiguracionCafeteria.getInstancia();
        comprobar(configuracion == ConfiguracionCafeteria.getInstancia(), "Singleton: instancia única");
        comprobar("Cafetería Java".equals(configuracion.getNombre()) && configuracion.getImpuesto() == 0.16, "Singleton: configuración");
        comprobar(new FabricaAmericano().crearBebida() instanceof CafeAmericano, "Factory Method");
        comprobar(new FabricaDesayuno().crearAlimento().descripcion().equals("Sándwich de jamón"), "Abstract Factory");
        BebidaPersonalizada bebida = new ConstructorBebida().tipo("Latte").tamano("Grande").leche("Avena").extra("Vainilla").construir();
        comprobar(bebida.toString().contains("Latte") && bebida.toString().contains("Avena"), "Builder: configuración válida");
        BebidaPersonalizada segunda = new ConstructorBebida().tipo("Capuchino").tamano("Chico").leche("Entera").construir();
        comprobar(segunda.toString().contains("Capuchino") && segunda.toString().contains("Sin extra"), "Builder: segunda configuración");
        boolean invalida=false; try { new ConstructorBebida().tipo("Latte").construir(); } catch (IllegalStateException e) { invalida=true; }
        comprobar(invalida, "Builder: rechaza incompleta");
        ProductoMenu original=new ProductoMenu("Muffin",28); ProductoMenu copia=(ProductoMenu)original.copiar(); copia.cambiarNombre("Muffin especial");
        comprobar(original.getNombre().equals("Muffin") && copia.getNombre().equals("Muffin especial"), "Prototype");
        GestorPedidos gestor=new GestorPedidos(new ServicioConsola()); gestor.confirmar("Café");
        ServicioRegistro registro=new ServicioRegistro(); new GestorPedidos(registro).confirmar("Capuchino");
        comprobar("Pedido confirmado: Capuchino".equals(registro.getUltimoMensaje()), "Dependency Injection");
        comprobar(FabricaEstatica.crearCafeDelDia().contains("Café") && FabricaEstatica.crearTeDelDia().contains("Té"), "Static Factory Method");
        comprobar("Café americano".equals(FabricaSimple.crear("americano").getNombre()) && FabricaSimple.crear(null)==null, "Simple Factory");
        PiscinaPases piscina=new PiscinaPases(1); PasePedido pase=piscina.obtener(7); piscina.liberar(pase);
        comprobar(piscina.obtener(8)==pase && piscina.obtener(9)==null, "Object Pool");
        CatalogoProductos catalogo=new CatalogoProductos(); comprobar(!catalogo.estaCargado(), "Lazy Initialization: antes");
        comprobar(catalogo.obtenerProductos().size()==4 && catalogo.estaCargado(), "Lazy Initialization: después");
        comprobar(CajaSucursal.obtener("Centro")==CajaSucursal.obtener("Centro") && CajaSucursal.obtener("Norte")!=CajaSucursal.obtener("Centro"), "Multiton");
        ServicioNotificaciones servicio=m -> {}; LocalizadorServicios.registrar("notificaciones",servicio);
        comprobar(LocalizadorServicios.obtener("notificaciones")==servicio, "Service Locator");
        comprobar(CasosUsoNuevos.probarDTO(), "DTO: no expone contraseña");
        PedidoDTO pedidoDTO = new PedidoDTO(101, "Ana", "Capuchino", 58.0);
        comprobar(pedidoDTO.getNumeroPedido() == 101
                && "Ana".equals(pedidoDTO.getNombreCliente())
                && "Capuchino".equals(pedidoDTO.getProducto())
                && pedidoDTO.getTotal() == 58.0, "DTO: transporta los datos del pedido");
        comprobar(CasosUsoNuevos.probarRemoteFacade(), "Remote Facade: coordina y controla falla");
        comprobar(CasosUsoNuevos.probarFacade(), "Facade: operación de alto nivel");
        comprobar(CasosUsoNuevos.probarProxy(), "Proxy: permiso y carga diferida");
        comprobar(CasosUsoNuevos.probarBridge(), "Bridge: abstracción e implementación separadas");
        comprobar(CasosUsoNuevos.probarFlyweight(), "Flyweight: reutiliza instancia por clave");
        comprobar(CasosUsoNuevos.probarAdapter(), "Adapter: implementa interfaz objetivo");
        comprobar(CasosUsoNuevos.probarComposite(), "Composite: estructura compuesta");
        comprobar(CasosUsoNuevos.probarDecorator(), "Decorator: combina responsabilidades");
        comprobar(CasosUsoNuevos.probarBusinessDelegate(), "Business Delegate: éxito y fallo controlado");
        comprobar(CasosUsoNuevos.probarExtensionObject(), "Extension Object: extensión opcional");
        comprobar(CasosUsoNuevos.probarRoleObject(), "Role Object: varios roles por identidad");
        AgenteCasosDeUso agente=new AgenteCasosDeUso();
        comprobar("Capuchino".equals(agente.nombreBebida("2")) && agente.resumenConfiguracion().contains("16.0%"), "Agente: casos anteriores");
        System.out.println("Todas las pruebas finalizaron correctamente.");
    }
    private static void comprobar(boolean correcto,String nombre) {
        if(!correcto) throw new AssertionError("Falló: "+nombre);
        System.out.println("[OK] "+nombre);
    }
}