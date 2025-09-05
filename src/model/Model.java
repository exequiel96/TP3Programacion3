package model;

import java.util.List;
import java.util.Random;

public class Model {
	
	private Casillero [][] matriz;
	private Solver solver;
	private SolverConPoda solverConPoda;
	private List<List<Casillero>> caminosPosibles;
	private List<Casillero> caminoValido;
	private long duracionSolver;
	private long duracionSolverConPoda;

	public Model(String ruta) {
		if(ruta != null) {
			this.matriz = Lector.cargarDesdeJson(ruta);
			this.solver = new Solver(matriz);
			this.solverConPoda = new SolverConPoda(matriz);
		}
		else {
			this.matriz = generarMatrizPorAzar(11,12);
			this.solver = new Solver(matriz);
			this.solverConPoda = new SolverConPoda(matriz);
		}
	}

	public int getValorCasillero(int fila, int col) {
		return this.matriz[fila][col].getValor();
	}

	public int[] obtenerFilasDeCamino() {
		int [] filas = new int [this.matriz.length + this.matriz[0].length - 1];
		for(int i = 0; i < filas.length; i++) {
			filas[i] = this.caminoValido.get(i).getFila();
		}
		return filas;
	}

	public int[] obtenerColumnasDeCamino() {
		int [] cols = new int [this.matriz.length + this.matriz[0].length - 1];
		for(int i = 0; i < cols.length; i++) {
			cols[i] = this.caminoValido.get(i).getCol();
		}
		return cols;
	}

	public boolean generarSolucion() {
		long inicioSolver = System.nanoTime();
		this.caminosPosibles = solver.resolver();
		long finSolver = System.nanoTime();
		this.duracionSolver = finSolver - inicioSolver;
		
		long inicioSolverPoda = System.nanoTime();
		solverConPoda.resolver();
		long finSolverPoda = System.nanoTime();
		this.duracionSolverConPoda = finSolverPoda - inicioSolverPoda;
		if(caminosPosibles.size() == 0)
			return false;
		else
			this.caminoValido = this.caminosPosibles.get(0);
		return true;
	}
	
	private Casillero[][] generarMatrizPorAzar(int filas, int columnas) {
		Casillero [][] mat = new Casillero[filas][columnas];
		Random r = new Random();
		for(int f = 0; f < filas; f++) {
			for(int c = 0; c < columnas; c++) {
				boolean valor = r.nextBoolean();
				if(valor)
					mat[f][c] = new Casillero(f, c, 1);
				else {
					mat[f][c] = new Casillero(f, c, -1);
				}
			}
		}
		return mat;
	}

	public List<List<Casillero>> getCaminos() {
		return solver.getCaminos();
	}
	
	public long getTiempoSolver() {
		return this.duracionSolver;
	}
	
	public long getTiempoSolverPoda() {
		return this.duracionSolverConPoda;
	}

	public int getCantCaminosSolver() {
		return solver.getCantCaminos();
	}
	
	public int getCantCaminosSolverConPoda() {
		return solverConPoda.getCantCaminos();
	}

	public int getFilas() {
		return matriz.length;
	}
	
	public int getColumnas() {
		return matriz[0].length;
	}
}
