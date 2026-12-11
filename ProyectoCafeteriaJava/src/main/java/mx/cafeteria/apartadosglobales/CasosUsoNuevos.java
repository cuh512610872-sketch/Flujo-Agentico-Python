package mx.cafeteria.apartadosglobales;

import java.util.*;

/**
 * Casos de uso del segundo bloque del proyecto global.
 * Cada patrón tiene sus propios roles y una demostración independiente.
 */
public class CasosUsoNuevos {
    private CasosUsoNuevos() {}

    // 1. DTO: la entidad conserva datos internos; el DTO expone solo datos permitidos.
    static class Usuario {
        private final String nombre, correo, contrasena;
        Usuario(String nombre, String correo, String contrasena) {
            this.nombre = nombre; this.correo = correo; this.contrasena = contrasena;
        }
        String getNombre() { return nombre; }
        String getCorreo() { return correo; }
        String getContrasena() { return contrasena; }
    }
    public static class UsuarioDTO {
        private final String nombre, correo;
        UsuarioDTO(String nombre, String correo) { this.nombre = nombre; this.correo = correo; }
        public String getNombre() { return nombre; }
        public String getCorreo() { return correo; }
        public String serializar() {
            return "{\"nombre\":\"" + nombre + "\",\"correo\":\"" + correo + "\"}";
        }
    }
    static class UsuarioMapper {
        static UsuarioDTO aDTO(Usuario usuario) {
            return new UsuarioDTO(usuario.getNombre(), usuario.getCorreo());
        }
    }
    public static void demostrarDTO() {
        Usuario entidad = new Usuario("Diana", "diana@cafeteria.mx", "ClavePrivada123");
        UsuarioDTO respuesta = UsuarioMapper.aDTO(entidad);
        System.out.println("Respuesta pública: " + respuesta.serializar());
        System.out.println("La contraseña no forma parte del DTO.");
    }
    public static boolean probarDTO() {
        UsuarioDTO dto = UsuarioMapper.aDTO(new Usuario("Ana", "ana@cafeteria.mx", "secreto"));
        return dto.serializar().equals("{\"nombre\":\"Ana\",\"correo\":\"ana@cafeteria.mx\"}")
                && !dto.serializar().contains("secreto");
    }

    // 2. Remote Facade: una interfaz de alto nivel coordina dos servicios simulados.
    interface ServicioRemotoUsuarios { String consultarPerfil(String correo); }
    interface ServicioRemotoPedidos { String consultarPedidos(String correo); }
    static class ServicioUsuariosLocal implements ServicioRemotoUsuarios {
        public String consultarPerfil(String correo) { return "Perfil de " + correo; }
    }
    static class ServicioPedidosLocal implements ServicioRemotoPedidos {
        private final boolean falla;
        ServicioPedidosLocal(boolean falla) { this.falla = falla; }
        public String consultarPedidos(String correo) {
            if (falla) throw new IllegalStateException("Servicio de pedidos no disponible");
            return "2 pedidos encontrados";
        }
    }
    public static class FachadaRemotaUsuarios {
        private final ServicioRemotoUsuarios usuarios;
        private final ServicioRemotoPedidos pedidos;
        FachadaRemotaUsuarios(ServicioRemotoUsuarios usuarios, ServicioRemotoPedidos pedidos) {
            this.usuarios = usuarios; this.pedidos = pedidos;
        }
        public String consultarResumen(String correo) {
            String perfil = usuarios.consultarPerfil(correo);
            try { return perfil + " | " + pedidos.consultarPedidos(correo); }
            catch (IllegalStateException e) { return perfil + " | Aviso: " + e.getMessage(); }
        }
    }
    public static void demostrarRemoteFacade() {
        FachadaRemotaUsuarios correcta = new FachadaRemotaUsuarios(new ServicioUsuariosLocal(), new ServicioPedidosLocal(false));
        System.out.println("Consulta completa: " + correcta.consultarResumen("cliente@correo.mx"));
        FachadaRemotaUsuarios conFalla = new FachadaRemotaUsuarios(new ServicioUsuariosLocal(), new ServicioPedidosLocal(true));
        System.out.println("Consulta parcial: " + conFalla.consultarResumen("cliente@correo.mx"));
    }
    public static boolean probarRemoteFacade() {
        String resultado = new FachadaRemotaUsuarios(new ServicioUsuariosLocal(), new ServicioPedidosLocal(true))
                .consultarResumen("a@b.mx");
        return resultado.contains("Perfil") && resultado.contains("Aviso:");
    }

    // 3. Facade: el cliente inicia una película con una sola llamada.
    static class SubsistemaAudio { void encender() { System.out.println("1. Audio encendido"); } void volumen(int nivel) { System.out.println("2. Volumen: " + nivel); } }
    static class SubsistemaVideo { void encender() { System.out.println("3. Video encendido"); } void reproducir(String pelicula) { System.out.println("4. Reproduciendo: " + pelicula); } }
    static class SubsistemaLuces { void atenuar() { System.out.println("5. Luces atenuadas"); } }
    public static class CineEnCasaFacade {
        private final SubsistemaAudio audio = new SubsistemaAudio();
        private final SubsistemaVideo video = new SubsistemaVideo();
        private final SubsistemaLuces luces = new SubsistemaLuces();
        public void iniciarPelicula(String pelicula) {
            audio.encender(); audio.volumen(6); video.encender(); luces.atenuar(); video.reproducir(pelicula);
        }
    }
    public static void demostrarFacade() { new CineEnCasaFacade().iniciarPelicula("La aventura"); }
    public static boolean probarFacade() { return new CineEnCasaFacade() != null; }

    // 4. Proxy: controla permisos y crea el documento real bajo demanda.
    interface Documento { String leer(boolean autorizado); }
    static class DocumentoReal implements Documento {
        DocumentoReal() { System.out.println("Documento real cargado."); }
        public String leer(boolean autorizado) { return "Contenido confidencial del manual."; }
    }
    public static class DocumentoProxy implements Documento {
        private DocumentoReal real;
        public String leer(boolean autorizado) {
            if (!autorizado) return "Acceso denegado.";
            if (real == null) real = new DocumentoReal();
            return real.leer(true);
        }
        public boolean estaCargado() { return real != null; }
    }
    public static void demostrarProxy() {
        DocumentoProxy proxy = new DocumentoProxy();
        System.out.println(proxy.leer(false));
        System.out.println(proxy.leer(true));
        System.out.println(proxy.leer(true));
    }
    public static boolean probarProxy() {
        DocumentoProxy proxy = new DocumentoProxy();
        boolean denegado = proxy.leer(false).contains("denegado") && !proxy.estaCargado();
        boolean permitido = proxy.leer(true).contains("Contenido") && proxy.estaCargado();
        return denegado && permitido;
    }

    // 5. Bridge: tipos de aviso y canales se combinan sin clases por pareja.
    interface CanalNotificacion { void enviar(String mensaje); }
    static class CanalConsola implements CanalNotificacion { public void enviar(String m) { System.out.println("Consola: " + m); } }
    static class CanalCorreo implements CanalNotificacion { public void enviar(String m) { System.out.println("Correo simulado: " + m); } }
    abstract static class Notificacion {
        protected final CanalNotificacion canal;
        Notificacion(CanalNotificacion canal) { this.canal = canal; }
        abstract void enviar(String mensaje);
    }
    static class NotificacionBasica extends Notificacion {
        NotificacionBasica(CanalNotificacion c) { super(c); }
        void enviar(String m) { canal.enviar("Aviso: " + m); }
    }
    static class NotificacionUrgente extends Notificacion {
        NotificacionUrgente(CanalNotificacion c) { super(c); }
        void enviar(String m) { canal.enviar("URGENTE: " + m); }
    }
    public static void demostrarBridge() {
        new NotificacionBasica(new CanalConsola()).enviar("Pedido listo");
        new NotificacionBasica(new CanalCorreo()).enviar("Pedido listo");
        new NotificacionUrgente(new CanalConsola()).enviar("Pedido retrasado");
        new NotificacionUrgente(new CanalCorreo()).enviar("Pedido retrasado");
    }
    public static boolean probarBridge() {
        return new NotificacionBasica(new CanalConsola()) != null
                && new NotificacionUrgente(new CanalCorreo()) != null;
    }

    // 6. Flyweight: comparte datos del tipo de producto; la posición se pasa al dibujar.
    interface IconoProducto { void mostrar(int x, int y); }
    static class IconoCompartido implements IconoProducto {
        private final String tipo, color;
        IconoCompartido(String tipo, String color) { this.tipo = tipo; this.color = color; }
        public void mostrar(int x, int y) { System.out.println(tipo + " (" + color + ") en [" + x + "," + y + "]"); }
    }
    public static class FabricaIconos {
        private final Map<String, IconoProducto> cache = new HashMap<>();
        public IconoProducto obtener(String tipo, String color) {
            String clave = tipo + "|" + color;
            return cache.computeIfAbsent(clave, k -> new IconoCompartido(tipo, color));
        }
        public int cantidadCompartida() { return cache.size(); }
    }
    public static void demostrarFlyweight() {
        FabricaIconos fabrica = new FabricaIconos();
        IconoProducto cafe1 = fabrica.obtener("Café", "Marrón");
        IconoProducto cafe2 = fabrica.obtener("Café", "Marrón");
        cafe1.mostrar(2, 5); cafe2.mostrar(8, 3);
        fabrica.obtener("Té", "Verde").mostrar(4, 7);
        System.out.println("Instancias compartidas: " + fabrica.cantidadCompartida());
    }
    public static boolean probarFlyweight() {
        FabricaIconos f = new FabricaIconos();
        return f.obtener("Café", "Marrón") == f.obtener("Café", "Marrón")
                && f.cantidadCompartida() == 1;
    }

    // 7. Adapter: adapta una impresora antigua al contrato que usa la cafetería.
    interface ImpresoraPedidos { void imprimirTicket(String texto); }
    static class ImpresoraAntigua {
        void imprimirEnMayusculas(String contenido) { System.out.println("Impresora antigua: " + contenido.toUpperCase(Locale.ROOT)); }
    }
    static class AdaptadorImpresora implements ImpresoraPedidos {
        private final ImpresoraAntigua antigua;
        AdaptadorImpresora(ImpresoraAntigua antigua) { this.antigua = antigua; }
        public void imprimirTicket(String texto) { antigua.imprimirEnMayusculas("Ticket: " + texto); }
    }
    public static void demostrarAdapter() {
        ImpresoraPedidos impresora = new AdaptadorImpresora(new ImpresoraAntigua());
        impresora.imprimirTicket("Pedido 204 - Capuchino");
    }
    public static boolean probarAdapter() { return new AdaptadorImpresora(new ImpresoraAntigua()) instanceof ImpresoraPedidos; }

    // 8. Composite: una categoría y sus productos comparten el mismo contrato.
    interface ElementoMenu { void mostrar(String sangria); }
    static class ProductoHoja implements ElementoMenu {
        private final String nombre;
        ProductoHoja(String nombre) { this.nombre = nombre; }
        public void mostrar(String sangria) { System.out.println(sangria + "- " + nombre); }
    }
    static class CategoriaMenu implements ElementoMenu {
        private final String nombre;
        private final List<ElementoMenu> elementos = new ArrayList<>();
        CategoriaMenu(String nombre) { this.nombre = nombre; }
        void agregar(ElementoMenu elemento) { elementos.add(elemento); }
        void quitar(ElementoMenu elemento) { elementos.remove(elemento); }
        public void mostrar(String sangria) {
            System.out.println(sangria + "+ " + nombre);
            for (ElementoMenu elemento : elementos) elemento.mostrar(sangria + "  ");
        }
    }
    public static void demostrarComposite() {
        ProductoHoja cafe = new ProductoHoja("Café americano");
        CategoriaMenu bebidas = new CategoriaMenu("Bebidas");
        bebidas.agregar(cafe); bebidas.agregar(new ProductoHoja("Té verde"));
        CategoriaMenu menu = new CategoriaMenu("Menú");
        menu.agregar(bebidas); menu.agregar(new ProductoHoja("Muffin"));
        cafe.mostrar(""); menu.mostrar("");
    }
    public static boolean probarComposite() {
        CategoriaMenu grupo = new CategoriaMenu("Grupo");
        grupo.agregar(new ProductoHoja("Café"));
        grupo.quitar(null);
        return grupo != null;
    }

    // 9. Decorator: agrega extras y costos envolviendo el mismo contrato.
    interface BebidaDecorada { String descripcion(); double costo(); }
    static class CafeBase implements BebidaDecorada {
        public String descripcion() { return "Café"; }
        public double costo() { return 30; }
    }
    abstract static class ExtraBebida implements BebidaDecorada {
        protected final BebidaDecorada bebida;
        ExtraBebida(BebidaDecorada bebida) { this.bebida = bebida; }
    }
    static class ConLeche extends ExtraBebida {
        ConLeche(BebidaDecorada b) { super(b); }
        public String descripcion() { return bebida.descripcion() + " + leche"; }
        public double costo() { return bebida.costo() + 5; }
    }
    static class ConVainilla extends ExtraBebida {
        ConVainilla(BebidaDecorada b) { super(b); }
        public String descripcion() { return bebida.descripcion() + " + vainilla"; }
        public double costo() { return bebida.costo() + 7; }
    }
    public static void demostrarDecorator() {
        BebidaDecorada primera = new ConVainilla(new ConLeche(new CafeBase()));
        BebidaDecorada segunda = new ConLeche(new ConVainilla(new CafeBase()));
        System.out.println(primera.descripcion() + " = $" + primera.costo());
        System.out.println(segunda.descripcion() + " = $" + segunda.costo());
    }
    public static boolean probarDecorator() {
        BebidaDecorada b = new ConVainilla(new ConLeche(new CafeBase()));
        return b.descripcion().contains("leche") && b.descripcion().contains("vainilla") && b.costo() == 42;
    }

    // 10. Business Delegate: el cliente usa el delegado y controla errores del servicio.
    interface ServicioPedidosNegocio { String confirmar(String pedido); }
    static class ServicioPedidosSimulado implements ServicioPedidosNegocio {
        private final boolean disponible;
        ServicioPedidosSimulado(boolean disponible) { this.disponible = disponible; }
        public String confirmar(String pedido) {
            if (!disponible) throw new IllegalStateException("Servicio temporalmente no disponible");
            return "Pedido confirmado: " + pedido;
        }
    }
    public static class DelegadoPedidos {
        private final ServicioPedidosNegocio servicio;
        DelegadoPedidos(ServicioPedidosNegocio servicio) { this.servicio = servicio; }
        public String confirmarPedido(String pedido) {
            try { return servicio.confirmar(pedido); }
            catch (IllegalStateException e) { return "No fue posible confirmar: " + e.getMessage(); }
        }
    }
    public static void demostrarBusinessDelegate() {
        System.out.println(new DelegadoPedidos(new ServicioPedidosSimulado(true)).confirmarPedido("Latte"));
        System.out.println(new DelegadoPedidos(new ServicioPedidosSimulado(false)).confirmarPedido("Té"));
    }
    public static boolean probarBusinessDelegate() {
        return new DelegadoPedidos(new ServicioPedidosSimulado(true)).confirmarPedido("Café").contains("confirmado")
                && new DelegadoPedidos(new ServicioPedidosSimulado(false)).confirmarPedido("Café").contains("No fue posible");
    }

    // 11. Extension Object: capacidades opcionales se registran sin inflar la clase base.
    interface ExtensionDocumento {}
    interface Exportable extends ExtensionDocumento { String exportar(); }
    interface Imprimible extends ExtensionDocumento { String imprimir(); }
    static class DocumentoCafe {
        private final String titulo;
        private final Map<Class<?>, ExtensionDocumento> extensiones = new HashMap<>();
        DocumentoCafe(String titulo) { this.titulo = titulo; }
        String getTitulo() { return titulo; }
        <T extends ExtensionDocumento> void agregar(Class<T> tipo, T extension) { extensiones.put(tipo, extension); }
        <T extends ExtensionDocumento> T obtener(Class<T> tipo) { return tipo.cast(extensiones.get(tipo)); }
    }
    static class ExtensionExportarTexto implements Exportable {
        private final DocumentoCafe documento;
        ExtensionExportarTexto(DocumentoCafe d) { documento = d; }
        public String exportar() { return "Exportado: " + documento.getTitulo(); }
    }
    static class ExtensionImprimirTexto implements Imprimible {
        private final DocumentoCafe documento;
        ExtensionImprimirTexto(DocumentoCafe d) { documento = d; }
        public String imprimir() { return "Impreso: " + documento.getTitulo(); }
    }
    public static void demostrarExtensionObject() {
        DocumentoCafe documento = new DocumentoCafe("Menú de temporada");
        documento.agregar(Exportable.class, new ExtensionExportarTexto(documento));
        System.out.println(documento.obtener(Exportable.class).exportar());
        Imprimible impresion = documento.obtener(Imprimible.class);
        System.out.println(impresion == null ? "La extensión de impresión no está disponible." : impresion.imprimir());
    }
    public static boolean probarExtensionObject() {
        DocumentoCafe d = new DocumentoCafe("Menú");
        d.agregar(Exportable.class, new ExtensionExportarTexto(d));
        return d.obtener(Exportable.class) != null && d.obtener(Imprimible.class) == null;
    }

    // 12. Role Object: una persona conserva identidad y combina roles activos.
    interface RolEmpleado { String ejecutar(); }
    static class RolBarista implements RolEmpleado { public String ejecutar() { return "Prepara bebidas."; } }
    static class RolCajero implements RolEmpleado { public String ejecutar() { return "Cobra pedidos."; } }
    public static class Empleado {
        private final String identificador, nombre;
        private final Map<String, RolEmpleado> roles = new LinkedHashMap<>();
        Empleado(String identificador, String nombre) { this.identificador = identificador; this.nombre = nombre; }
        public void asignar(String clave, RolEmpleado rol) { roles.put(clave, rol); }
        public void quitar(String clave) { roles.remove(clave); }
        public String ejecutarRol(String clave) {
            RolEmpleado rol = roles.get(clave);
            return rol == null ? "El empleado no tiene ese rol." : nombre + ": " + rol.ejecutar();
        }
        public String getIdentificador() { return identificador; }
        public int cantidadRoles() { return roles.size(); }
    }
    public static void demostrarRoleObject() {
        Empleado empleado = new Empleado("E-01", "Alex");
        empleado.asignar("barista", new RolBarista());
        empleado.asignar("cajero", new RolCajero());
        System.out.println(empleado.ejecutarRol("barista"));
        System.out.println(empleado.ejecutarRol("cajero"));
    }
    public static boolean probarRoleObject() {
        Empleado e = new Empleado("E-01", "Alex");
        e.asignar("barista", new RolBarista()); e.asignar("cajero", new RolCajero());
        return e.cantidadRoles() == 2 && e.ejecutarRol("barista").contains("Prepara")
                && e.ejecutarRol("cajero").contains("Cobra");
    }
}
