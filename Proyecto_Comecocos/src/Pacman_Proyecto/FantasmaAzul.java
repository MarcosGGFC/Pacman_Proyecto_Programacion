package Pacman_Proyecto;

import java.util.Random;

public class FantasmaAzul extends Fantasma {
	
	private Random random = new Random();
	
	public FantasmaAzul(int filaInicial, int columnaInicial) {
        super(filaInicial, columnaInicial);
    }
	
	  @Override
	    public void mover(Mapa mapa) {
		  
	        Pacman pacman = mapa.getPacman();
	        
	        if (pacman == null) return;

	        int decision = random.nextInt(100);

	        if (decision < 40) { 
	            perseguir(mapa, pacman);
	        } else {
	            moverAleatorio(mapa);
	        }
	    }
	   
}
