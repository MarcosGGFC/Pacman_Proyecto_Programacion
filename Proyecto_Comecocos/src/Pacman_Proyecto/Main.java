package Pacman_Proyecto;

import java.util.Scanner;

import java.io.File;

public class Main {

	private static Pacman pacman;
	private static FantasmaRojo rojo;
	private static FantasmaAzul azul;
	private static FantasmaNaranja naranja;
	private static FantasmaRosa rosa;
	private static Entidad[] fantasmas;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		boolean jugarOtraVez = false;

		do {

			mostrarTitulo();

			File nivelElegido = seleccionarArchivoNivel(sc); // Creas un objeto con la ruta, el nombre y permisos que te da el metodo.

			if (nivelElegido == null)
				return; // En caso de haber un error finaliza el juego.

			// Crea el objeto mapa, carga los muros y puntos de la ruta del archivo con getPath().
			Mapa mapa = new Mapa(nivelElegido.getPath());

			// Coloca los objetos "Entidades" (Fantasmas y Pacman) en el mapa.
			inicializarEntidades(mapa);

			mapa.setPacman(pacman); // Guarda pacman en el mapa para que pueda comer.

			while (mapa.getPuntosRestantes() > 0) { // CICLO DE TURNOS

				// Se vuelve a dibujar el mapa pero con cambios.
				mapa.dibujar(pacman, rojo, azul, naranja, rosa);

				System.out.print("Mueve (WASD): ");
				String mov = sc.nextLine().toUpperCase();

				pacman.establecerDireccion(mov); // Procesa el movimiento que se quiere hacer.

				// --------- MOVIMIENTO ENTIDADES -----------
				pacman.mover(mapa);
				for (Entidad fantasma : fantasmas)
					fantasma.mover(mapa);

				// --------- COMER SI ES POSIBLE ------------
				mapa.comerPunto(pacman.getF(), pacman.getC());

				// --------- DERROTA --------------
				if (comprobarDerrota(pacman, fantasmas)) {
					break; // Sale solo del while.
				}

				System.out.println("Puntos restantes: " + mapa.getPuntosRestantes());

			}

			if (mapa.getPuntosRestantes() == 0)
				System.out.println("¡Felicidades, NIVEL COMPLETADO!");

			jugarOtraVez = volverAJugar(sc); // Pregunta si te apetece volver a jugar

		} while (jugarOtraVez);

		sc.close();

	}

	// -------------------------------------------------------------

	private static void mostrarTitulo() {

		System.out.println("######################################################################");
		System.out.println("##                                                                  ##");
		System.out.println("##  ######   ####    ####           ##     ##   ####   ##   ##      ##");
		System.out.println("##  ##  ##  ##  ##  ##              ###   ###  ##  ##  ###  ##      ##");
		System.out.println("##  ######  ######  ##      ######  #### ####  ######  #### ##      ##");
		System.out.println("##  ##      ##  ##  ##              ## ### ##  ##  ##  ## ####      ##");
		System.out.println("##  ##      ##  ##   ####           ##     ##  ##  ##  ##  ###      ##");
		System.out.println("##                                                                  ##");
		System.out.println("######################################################################");
		System.out.println("---------------------------- Java Edition ----------------------------");
		System.out.println();
	}

	private static File seleccionarArchivoNivel(Scanner sc) {

		// Crea un objeto "carpeta" que apunta al directorio "niveles".
		File carpeta = new File("niveles");
		// Crea un array "archivos" con el contenido de "carpeta" si su extensión es
		// .txt.
		File[] archivos = carpeta.listFiles((dir, nombre) -> nombre.endsWith(".txt"));
		// Comprobación de si existen niveles.
		if (archivos == null || archivos.length == 0) {
			System.out.println("Error: No se encontró la carpeta 'niveles' o está vacía.");
			return null;
		}
		int opcion = -1;

		while (opcion < 1 || opcion > archivos.length) {
			// En caso de haberlos, lista los niveles.
			System.out.println("\n--- SELECCIONA NIVEL ---");
			for (int i = 0; i < archivos.length; i++) {
				System.out.println((i + 1) + ". " + archivos[i].getName());
			}
			System.out.print("Introduce el número del nivel (1-" + archivos.length + "): ");

			try {
				opcion = sc.nextInt();
				sc.nextLine();

				if (opcion < 1 || opcion > archivos.length) {
					System.out.println("Error: Esa opción no existe.");
				}
			} catch (Exception e) {
				System.out.println("Error: ¡Escribe un número entero!");
				sc.nextLine();
				opcion = -1;
			}
		}
		// Devuelve el objeto del archivo seleccionado.
		return archivos[opcion - 1];

	}

	private static void inicializarEntidades(Mapa mapa) {
		
		int filaEsqAba = mapa.getFilas() - 2;
	    int columnaEsqAba = mapa.getColumnas() - 2;

		pacman = new Pacman(1, 1);
		rojo = new FantasmaRojo(filaEsqAba, columnaEsqAba);
		azul = new FantasmaAzul(filaEsqAba, columnaEsqAba);
		naranja = new FantasmaNaranja(filaEsqAba, columnaEsqAba);
		rosa = new FantasmaRosa(filaEsqAba, columnaEsqAba);
		
		// Para facilitar la repetición de codigo se crea un array de fantasmas.
		fantasmas = new Entidad[] { rojo, azul, naranja, rosa };

	}

	private static boolean comprobarDerrota(Pacman pacman, Entidad[] enemigos) {

		for (Entidad f : enemigos) {
			if (pacman.getF() == f.getF() && pacman.getC() == f.getC()) {
				String nombre = f.getClass().getSimpleName().replace("Fantasma", "").toUpperCase();
				System.out.println("¡TE HA ATRAPADO EL FANTASMA " + nombre + "!");
				return true;
			}
		}
		return false;
	}

	private static boolean volverAJugar(Scanner sc) {

		System.out.print("\n¿Quieres jugar otra partida? (S/N): ");
		String respuesta = sc.next().toUpperCase();

		if (respuesta.equals("S")) {
			return true;
		} else {
			return false;
		}
	}

}
