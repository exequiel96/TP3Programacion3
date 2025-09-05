package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.List;

import model.Casillero;

public class Assert {

	public static void iguales(List<Casillero> esperado, List<Casillero> camino) {
		assertEquals(esperado.size(), camino.size());
		for(int i = 0; i < esperado.size(); i++) {
			assertTrue(camino.get(i).equals(esperado.get(i)));
			assertEquals(i, camino.indexOf(camino.get(i)));
		}
	}
}
