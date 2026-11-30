package mx.cafeteria.factorymethod;
public class FabricaChocolate extends CreadorBebidas { public Bebida crearBebida(){return new ChocolateCaliente();} }
