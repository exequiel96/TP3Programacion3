package test;

import static org.junit.Assert.*;

import java.util.List;

import org.junit.Test;

import model.Casillero;
import model.Solver;

public class SolverTest {
	
	@Test
	public void unCaminoValidoTest() {
		Casillero [][] mat = Auxiliares.generarMatrizUnCamino(2,3);
		Solver solver = new Solver(mat);
		List<Casillero> esperado = Auxiliares.generarUnicoCaminoValidoTest(mat);
		Assert.iguales(esperado, solver.resolver().get(0));
	}
	
	@Test
	public void noExisteCaminoValidoTest() {
		Casillero [][] mat = Auxiliares.generarMatrizSinCamino(2,3);
		Solver solver = new Solver(mat);
		assertNull(solver.getCaminos());
	}
	
	@Test
	public void todosCaminosValidosTest() {
		Casillero [][] mat = Auxiliares.generarMatrizDosCaminos(2,3);
		Solver solver = new Solver(mat);
		List<List<Casillero>> esperado = Auxiliares.generarDosCaminosValidosTest(mat);
		List<List<Casillero>> caminosHalladosPorSolver = solver.resolver();
		List<Casillero> camino1 = esperado.get(0);
		List<Casillero> camino2 = esperado.get(1);
		List<Casillero> camino3 = esperado.get(2);		
		Assert.iguales(camino1, caminosHalladosPorSolver.get(0));
		Assert.iguales(camino2, caminosHalladosPorSolver.get(1));
		Assert.iguales(camino3, caminosHalladosPorSolver.get(2));
	}
}
