package mx.cafeteria.builder;
/** Builder: permite configurar una bebida paso a paso. */
public class ConstructorBebida {
 private String tipo="Latte",tamano="Mediano",leche="Entera",extra="Sin extra";
 public ConstructorBebida tipo(String v){tipo=v;return this;}
 public ConstructorBebida tamano(String v){tamano=v;return this;}
 public ConstructorBebida leche(String v){leche=v;return this;}
 public ConstructorBebida extra(String v){extra=v;return this;}
 public BebidaPersonalizada construir(){return new BebidaPersonalizada(tipo,tamano,leche,extra);}
}
