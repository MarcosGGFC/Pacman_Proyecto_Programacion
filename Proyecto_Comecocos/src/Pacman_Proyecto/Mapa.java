package Pacman_Proyecto;

import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;

public class Mapa {

	
	// --- ATRIBUTOS  ------
	private char[][] celdas;
	private int filas;
	private int columnas;
	private int comida;
	private Pacman pacman;
	
	// --- ATRIBUTOS PARA LOS COLORES DE LAS ENTIDADES ---------------
	private static final String RESET = "\u001B[0m";
	private static final String AMARILLO = "\u001B[33m";
	private static final String ROJO = "\u001B[31m";
	private static final String AZUL = "\u001B[34m";
	private static final String NARANJA = "\u001B[38;5;208m";
	private static final String ROSA = "\u001B[95m";

	public Mapa(String rutaArchivo) {
		cargarNivel(rutaArchivo);
	}
	
	
	private void cargarNivel(String ruta) {

		ArrayList<String> lineasLeidas = new ArrayList<>();

		comida = 0;

		try (BufferedReader buff = new BufferedReader(new FileReader(ruta))) {
			String linea;
			while ((linea = buff.readLine()) != null) {
				String lineaSinEspacios = linea.replace(" ", "");
	            if (!lineaSinEspacios.isEmpty()) {
	                lineasLeidas.add(lineaSinEspacios);
	            }
			}
		} catch (IOException e) {
			System.err.println("Error al leer el archivo: " + e.getMessage());
		}

		this.filas = lineasLeidas.size();
		this.columnas = lineasLeidas.get(0).length();
		// Se crea la matriz donde se va a jugar.
		this.celdas = new char[filas][columnas];

		for (int fila = 0; fila < filas; fila++) {
	        for (int columna = 0; columna < columnas; columna++) {
	            char caracter = lineasLeidas.get(fila).charAt(columna);
	            if (caracter == '.') {
	                celdas[fila][columna] = '.';
	                comida++;
	            } else celdas[fila][columna] = caracter;
	           
	        }
	    
		}

	}

	public void dibujar(Pacman pacman, FantasmaRojo rojo, FantasmaAzul azul, FantasmaNaranja naranja, FantasmaRosa rosa) {

		for (int i = 0; i < filas; i++) {

			for (int j = 0; j < columnas; j++) {

				if (i == pacman.getF() && j == pacman.getC()) {
					System.out.print(AMARILLO + "C " + RESET);
				} else if (i == rojo.getF() && j == rojo.getC()) {
					System.out.print(ROJO + "R " + RESET);
				} else if (i == azul.getF() && j == azul.getC()) {
					System.out.print(AZUL + "A " + RESET);
				} else if (i == naranja.getF() && j == naranja.getC()) {
					System.out.print(NARANJA + "N " + RESET);
				} else if (i == rosa.getF() && j == rosa.getC()) {
					System.out.print(ROSA + "P " + RESET);
				} else {
					System.out.print(celdas[i][j] + " ");
				}
			}
			System.out.println();
		}
	}

	public boolean esMuro(int fila, int columna) {
    	
        if ((fila < 0) || (fila >= filas) || (columna < 0) || (columna >= columnas)) {
        	return true; // Fuera de límites.
        } else if (celdas[fila][columna] == '#') {
        	return true; // Obstaculo.
        } else return false; // Se puede mover a la posición [fila,columna]
        
    }

    public void comerPunto(int fila, int columna) {
    	
        if (celdas[fila][columna] == '.') { // Si en la posición habia comida se la come.
            celdas[fila][columna] = ' ';
            comida--;
        }
        
    }

	public int getPuntosRestantes() {
		return comida;
	}

	public void setPacman(Pacman pacman) {
		this.pacman = pacman;
	}

	public Pacman getPacman() {
		return this.pacman;
	}
	
	public int getFilas() {
	    return celdas.length;
	}

	public int getColumnas() {
	    return celdas[0].length;
	}

}
