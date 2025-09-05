package model;

import java.util.ArrayList;
import java.util.List;

public class SolverConPoda {

	private Casillero [][] matriz;
	private List<Casillero> actual;
	private List<List<Casillero>> caminosValidos;
	private int cantCaminos;
	
	public SolverConPoda(Casillero[][] matriz) {
		this.matriz = matriz;
		this.cantCaminos = 0;
	}

	public List<List<Casillero>> resolver() {
		this.actual = new ArrayList<>();
		this.caminosValidos = new ArrayList<>();
		generarDesde(0,0,0);
		return caminosValidos;
	}

	private void generarDesde(int fila, int col, int sumaActual) {
		this.actual.add(this.matriz[fila][col]);
		sumaActual += this.matriz[fila][col].getValor();
		if(fila == this.matriz.length - 1 && col == this.matriz[0].length - 1) {
			this.cantCaminos++;
			if(sumaActual == 0) {
				caminosValidos.add(clonar(actual));
			}
		}
		else if(!caminoValido(sumaActual, fila, col)) {
			actual.remove(actual.size()- 1);
			return;
		}
		else {
			if(fila + 1 < this.matriz.length ) {
				generarDesde(fila + 1, col, sumaActual);
			}
			if(col + 1 < this.matriz[0].length)
				generarDesde(fila, col + 1, sumaActual);
		}
		actual.remove(actual.size() - 1);
	}
	
	private boolean caminoValido(int sumaActual, int fila, int col) {
		int maximoPosible = sumaActual + cantPasosRestantes(fila, col);  
		int minimoPosible = sumaActual - cantPasosRestantes(fila, col);  
		return minimoPosible <= 0 && 0 <= maximoPosible;
	}

	private int cantPasosRestantes(int fila, int col) {
		return (this.matriz[0].length - col - 1) + (this.matriz.length - fila - 1);
	}

	private List<Casillero> clonar(List<Casillero> actual2) {
		List<Casillero> ret = new ArrayList<Casillero>();
		for(Casillero c : actual2) {
			ret.add(c);
		}
		return ret;
	}
	
	public List<List<Casillero>> getCaminos(){
		return this.caminosValidos;
	}
	
	public int getCantCaminos() {
		return this.cantCaminos;
	}
}
