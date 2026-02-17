package Pacman_Proyecto;

public abstract class Entidad {
	
	private int fila;
	private int columna;
	
	public Entidad(int filaInicial, int columnaInicial) {
        this.fila = filaInicial;
        this.columna = columnaInicial;
    }

	public int getF() {
		return fila;
	}

	public void setF(int fila) {
		this.fila = fila;
	}

	public int getC() {
		return columna;
	}

	public void setC(int columna) {
		this.columna = columna;
	}

	public abstract void mover(Mapa mapa);

}