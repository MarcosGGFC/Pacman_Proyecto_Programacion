package Pacman_Proyecto;

public class Pacman extends Entidad {
	
	private String tecla;

    public Pacman(int x, int y) {
        super(x, y);
    }
    
    public void establecerDireccion(String tecla) {
        this.tecla = tecla;
    }

    @Override
    public void mover(Mapa mapa) {
    	
        int nuevaF = getF();
        int nuevaC = getC();

        if (tecla == null) return;

        switch (tecla) {
            case "W" -> nuevaF--; // Arriba 
            case "S" -> nuevaF++; // Abajo 
            case "A" -> nuevaC--; // Izquierda 
            case "D" -> nuevaC++; // Derecha
        }

        if (!mapa.esMuro(nuevaF, nuevaC)) {
            setF(nuevaF);
            setC(nuevaC);
        }
    }
}