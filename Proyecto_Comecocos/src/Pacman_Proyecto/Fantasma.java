package Pacman_Proyecto;

import java.util.Random;

public abstract class Fantasma extends Entidad {

	public Fantasma(int fila, int columna) {
		super(fila, columna);
	}

	@Override
	public void mover(Mapa mapa) {
		// Movimiento aleatorio simple
		int direccion = (int) (Math.random() * 4);
		int nuevaF = getF();
		int nuevaC = getC();

		switch (direccion) {
		case 0 -> nuevaF--; // Arriba
		case 1 -> nuevaF++; // Abajo
		case 2 -> nuevaC--; // Izquierda
		case 3 -> nuevaC++; // Derecha
		}

		// Solo se mueven si no hay muro
		if (!mapa.esMuro(nuevaF, nuevaC)) {
			setF(nuevaF);
			setC(nuevaC);
		}
	}

	protected void perseguir(Mapa mapa, Pacman p) { // Mediante distancia Euclidiana
		int mejorF = getF();
		int mejorC = getC();
		double distanciaMinima = Double.MAX_VALUE;

		int[][] direcciones = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

		// Revisamos por cada dirección.
		for (int[] dir : direcciones) {
			// Cordenadas hipoteticas.
			int nuevaFila = getF() + dir[0];
			int nuevaColumna = getC() + dir[1];
			//Si es muro no lo intento
			if (!mapa.esMuro(nuevaFila, nuevaColumna)) {
				// Teorema de Pitágoras, calcula distancia linea recta desde ese paso hasta pacman.
				double dist = Math.sqrt(Math.pow(p.getF() - nuevaFila, 2) + Math.pow(p.getC() - nuevaColumna, 2));
				// Si es mejor (deja mas cerca a Pacman) este paso que el anterior.
				if (dist < distanciaMinima) {
					distanciaMinima = dist;
					mejorF = nuevaFila;
					mejorC = nuevaColumna;
				}
			}
		}
		setF(mejorF);
		setC(mejorC);
	}

	protected void moverAleatorio(Mapa mapa) {
		Random random = new Random();
		int direccion = random.nextInt(4);
		int nuevaFila = getF(), nuevaColumna = getC();

		switch (direccion) {
			case 0 -> nuevaFila--; // Arriba
			case 1 -> nuevaFila++; // Abajo
			case 2 -> nuevaColumna--; // Izquierda
			case 3 -> nuevaColumna++; // Derecha
		}

		if (!mapa.esMuro(nuevaFila, nuevaColumna)) {
			setF(nuevaFila);
			setC(nuevaColumna);
		}
	}
}