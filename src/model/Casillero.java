package model;


public class Casillero {

	private int fila;
	private int col;
	private int valor;
	
	public Casillero(int fila, int col, int valor) {
		this.fila = fila; 
		this.col = col;
		this.valor = valor;
	}

	public int getFila() {
		return fila;
	}

	public void setFila(int fila) {
		this.fila = fila;
	}

	public int getCol() {
		return col;
	}

	public void setCol(int col) {
		this.col = col;
	}

	public int getValor() {
		return valor;
	}

	public void setValor(int valor) {
		this.valor = valor;
	}
	
	@Override
	public boolean equals(Object casillero) {
		if(this == casillero)
			return true;
		else {
			Casillero other = (Casillero) casillero;
			return this.fila == other.fila && this.col == other.col && this.valor == other.valor;
		}
	}
	
}
