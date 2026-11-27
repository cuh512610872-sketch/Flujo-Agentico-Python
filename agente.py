"""Agente que genera casos de uso para un sistema de biblioteca."""
from patrones import (
    EstrategiaDetallada, EstrategiaSimple,
    FabricaCasosUso, ObservadorConsola, Sujeto
)

class AgenteBiblioteca:
    def __init__(self, detallado=False):
        # Strategy: selecciona cómo redactar la descripción.
        if detallado:
            self.estrategia = EstrategiaDetallada()
        else:
            self.estrategia = EstrategiaSimple()

        # Factory Method: crea los casos de uso.
        self.fabrica = FabricaCasosUso()

        # Observer: recibe avisos cuando se crea un caso.
        self.sujeto = Sujeto()
        self.sujeto.agregar_observador(ObservadorConsola())

    def construir_caso(self, nombre, accion):
        descripcion = self.estrategia.generar(accion)
        caso = self.fabrica.crear_caso(nombre, descripcion)
        self.sujeto.notificar(f"Se creó el caso de uso: {nombre}")
        return caso

def main():
    print("=== AGENTE GENERADOR DE CASOS DE USO ===")
    print("Sistema: Biblioteca")
    agente = AgenteBiblioteca(detallado=True)

    solicitudes = [
        ("Registrar usuario", "registrar un usuario en la biblioteca"),
        ("Prestar libro", "solicitar el préstamo de un libro"),
        ("Devolver libro", "devolver un libro prestado"),
    ]

    for nombre, accion in solicitudes:
        caso = agente.construir_caso(nombre, accion)
        print()
        print(caso.mostrar())
        print("-" * 40)

if __name__ == "__main__":
    main()
