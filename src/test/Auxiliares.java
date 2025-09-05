package test;

import java.util.ArrayList;
import java.util.List;

import model.Casillero;

public class Auxiliares {

	public static Casillero[][] generarMatrizUnCamino(int filas, int columnas) {
		Casillero[][] mat = new Casillero [filas][columnas];
		for(int f = 0; f < mat.length; f++) {
			for(int c  = 0; c < mat[0].length; c++) {
				if(c == mat[0].length - 1){
					Casillero casillero = new Casillero(f, c, -1);
					mat[f][c] = casillero;
				}	
				else {
					Casillero casillero = new Casillero(f, c, 1);
					mat[f][c] = casillero;
				}
			}
		}
		return mat;
	}

	public static List<Casillero> generarUnicoCaminoValidoTest(Casillero[][] mat) {
		List<Casillero> casilleros = new ArrayList<Casillero>();
		casilleros.add(new Casillero(0, 0, 1));
		casilleros.add(new Casillero(0, 1, 1));
		casilleros.add(new Casillero(0, 2, -1));
		casilleros.add(new Casillero(1, 2, -1));
		return casilleros;
	}

	public static void imprimir(Casillero[] esperado) {
		for(int i = 0; i < esperado.length; i++) {
			System.out.println("Fila esperado: " + esperado[i].getFila() + ", Col esperado: " + esperado[i].getCol() + ", Valor esp: " + esperado[i].getValor());
		}
	}

	public static Casillero[][] generarMatrizSinCamino(int filas, int columnas) {
		Casillero[][] mat = new Casillero [filas][columnas];
		for(int f = 0; f < mat.length; f++) {
			for(int c  = 0; c < mat[0].length; c++) {
				Casillero casillero = new Casillero(f, c, 1);
				mat[f][c] = casillero;
			}
		}
		return mat;
	}

	public static Casillero[][] generarMatrizDosCaminos(int filas, int columnas) {
		Casillero[][] mat = new Casillero [filas][columnas];
		for(int f = 0; f < mat.length; f++) {
			for(int c  = 0; c < mat[0].length; c++) {
				if((f + c) % 2 == 0 ) {
					Casillero casillero = new Casillero(f, c, 1);
					mat[f][c] = casillero;
				}
				else {
					Casillero casillero = new Casillero(f, c, -1);
					mat[f][c] = casillero;
				}
			}
		}
		return mat;
	}

	public static List<List<Casillero>> generarDosCaminosValidosTest(Casillero[][] mat) {
		List<List<Casillero>> caminos = new ArrayList<List<Casillero>>();
		caminos.add(new ArrayList<Casillero>());
		caminos.get(0).add(new Casillero(0,0,1));
		caminos.get(0).add(new Casillero(1,0,-1));
		caminos.get(0).add(new Casillero(1,1,1));
		caminos.get(0).add(new Casillero(1,2,-1));
		caminos.add(new ArrayList<Casillero>());
		caminos.get(1).add(new Casillero(0,0,1));
		caminos.get(1).add(new Casillero(0,1,-1));
		caminos.get(1).add(new Casillero(1,1,1));
		caminos.get(1).add(new Casillero(1,2,-1));
		caminos.add(new ArrayList<Casillero>());
		caminos.get(2).add(new Casillero(0,0,1));
		caminos.get(2).add(new Casillero(0,1,-1));
		caminos.get(2).add(new Casillero(0,2,1));
		caminos.get(2).add(new Casillero(1,2,-1));
		return caminos;
	}
}
