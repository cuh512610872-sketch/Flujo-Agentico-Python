"""Pruebas básicas. Ejecutar con: python -m unittest pruebas.py"""
import unittest
from agente import AgenteBiblioteca
from patrones import EstrategiaSimple, EstrategiaDetallada, FabricaCasosUso

class PruebasPatrones(unittest.TestCase):
    def test_estrategia_simple(self):
        resultado = EstrategiaSimple().generar("registrar usuario")
        self.assertIn("registrar usuario", resultado)

    def test_estrategia_detallada(self):
        resultado = EstrategiaDetallada().generar("prestar libro")
        self.assertIn("Pasos", resultado)

    def test_fabrica_crea_caso(self):
        caso = FabricaCasosUso().crear_caso("Prueba", "Descripción")
        self.assertEqual(caso.nombre, "Prueba")

    def test_agente_construye_caso(self):
        caso = AgenteBiblioteca().construir_caso(
            "Devolver libro", "devolver un libro"
        )
        self.assertEqual(caso.nombre, "Devolver libro")
        self.assertIn("devolver un libro", caso.descripcion)

if __name__ == "__main__":
    unittest.main()
