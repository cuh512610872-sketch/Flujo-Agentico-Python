package mx.cafeteria.factorymethod;
/** Clase del módulo factorymethod; implementa una parte del sistema de cafetería. */
public class FabricaAmericano extends CreadorBebidas { public Bebida crearBebida(){return new CafeAmericano();} }
