package mx.cafeteria.singleton;
/** Singleton: conserva una única configuración general. */
public class ConfiguracionCafeteria {
 private static ConfiguracionCafeteria instancia;
 private final String nombre = "Cafetería Java";
 private final double impuesto = 0.16;
 private ConfiguracionCafeteria() {}
 public static ConfiguracionCafeteria getInstancia() {
  if (instancia == null) instancia = new ConfiguracionCafeteria();
  return instancia;
 }
 public String getNombre(){ return nombre; }
 public double getImpuesto(){ return impuesto; }
}
