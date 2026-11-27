"""Tres patrones de diseño aplicados a una biblioteca."""
from abc import ABC, abstractmethod

# STRATEGY: permite cambiar la forma de redactar un caso de uso.
class EstrategiaCasoUso(ABC):
    @abstractmethod
    def generar(self, accion):
        pass

class EstrategiaSimple(EstrategiaCasoUso):
    def generar(self, accion):
        return f"El usuario desea {accion}."

class EstrategiaDetallada(EstrategiaCasoUso):
    def generar(self, accion):
        return (f"Objetivo: {accion}.\n"
                "Pasos:\n"
                "1. El usuario solicita la operación.\n"
                "2. El sistema valida la información.\n"
                "3. El sistema confirma el resultado.")

# FACTORY METHOD: crea los objetos CasoUso.
class CasoUso:
    def __init__(self, nombre, descripcion):
        self.nombre = nombre
        self.descripcion = descripcion

    def mostrar(self):
        return f"Caso de uso: {self.nombre}\n{self.descripcion}"

class FabricaCasosUso:
    def crear_caso(self, nombre, descripcion):
        return CasoUso(nombre, descripcion)

# OBSERVER: avisa cuando se crea un caso de uso.
class Observador(ABC):
    @abstractmethod
    def actualizar(self, mensaje):
        pass

class ObservadorConsola(Observador):
    def actualizar(self, mensaje):
        print(f"[NOTIFICACIÓN] {mensaje}")

class Sujeto:
    def __init__(self):
        self.observadores = []

    def agregar_observador(self, observador):
        self.observadores.append(observador)

    def notificar(self, mensaje):
        for observador in self.observadores:
            observador.actualizar(mensaje)
