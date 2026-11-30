package mx.cafeteria.builder;
/** Producto terminado construido con Builder. */
public class BebidaPersonalizada {
 private final String tipo,tamano,leche,extra;
 BebidaPersonalizada(String t,String z,String l,String e){tipo=t;tamano=z;leche=l;extra=e;}
 public String toString(){return tipo+" | Tamaño: "+tamano+" | Leche: "+leche+" | Extra: "+extra;}
}
