package controller;

import java.util.List;

import model.Casillero;
import model.Model;

public class Controller {

	private Model model;
	
	public Controller(String ruta) {
		this.model = new Model(ruta);
	}

	public String getValorCasillero(int fila, int col) {
		return Integer.toString(model.getValorCasillero(fila,col));
	}
	
	public List<List<Casillero>> getCaminos() {
		return model.getCaminos();
	}

	public int[] obtenerFilasCamino() {
		return model.obtenerFilasDeCamino();
	}

	public int[] obtenerColumnasCamino() {
		return model.obtenerColumnasDeCamino();
	}

	public boolean generarSolucion() {
		return model.generarSolucion();
	}

	public String getTiempoSolver() {
		return Long.toString(model.getTiempoSolver());
	}

	public String getTiempoSolverConPoda() {
		return Long.toString(model.getTiempoSolverPoda());
	}

	public String getCantCaminosSolver() {
		return Integer.toString(model.getCantCaminosSolver());
	}
	
	public String getCantCaminosSolverConPoda() {
		return Integer.toString(model.getCantCaminosSolverConPoda());
	}

	public int getFilas() {
		return model.getFilas();
	}

	public int getColumnas() {
		return model.getColumnas();
	}

}
