package model;

import java.io.FileReader;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;

public class Lector {

    public static Casillero[][] cargarDesdeJson(String path) {
        Gson gson = new Gson();
        int[][] valores = null;

        try (FileReader reader = new FileReader(path)) {
            Type tipoMatriz = new TypeToken<int[][]>() {}.getType();
            valores = gson.fromJson(reader, tipoMatriz);
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (valores == null) {
            return null;
        }
        Casillero[][] matriz = new Casillero[valores.length][valores[0].length];

        for (int f = 0; f < valores.length; f++) {
            for (int c = 0; c < valores[0].length; c++) {
                matriz[f][c] = new Casillero(f, c, valores[f][c]);
            }
        }

        return matriz;
    }
}