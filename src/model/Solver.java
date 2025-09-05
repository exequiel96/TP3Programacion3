package model;

import java.util.ArrayList;
import java.util.List;

public class Solver {

	private Casillero [][] matriz;
	private List<Casillero> actual;
	private List<List<Casillero>> caminosValidos;
	private int cantCaminos;
	
	public Solver(Casillero[][] matriz) {
		this.matriz = matriz;
		this.cantCaminos = 0;
	}

	public List<List<Casillero>> resolver() {
		this.actual = new ArrayList<Casillero>();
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
		else {
			if(col + 1 < this.matriz[0].length)
				generarDesde(fila, col + 1, sumaActual);
			if(fila + 1 < this.matriz.length ) {
				generarDesde(fila + 1, col, sumaActual);
			}
		}
		actual.remove(actual.size() - 1);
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
