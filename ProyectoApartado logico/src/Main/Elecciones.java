package Main;

import java.util.List;
import java.util.Scanner;

import Dominio.CandiVotan;
import LogicaMetodos.Implementacion;

public class Elecciones {

	public static void main(String[] args) {

		Scanner lectura = null;

		int candidatos, votantes, eleccion;
		Implementacion imp = new Implementacion();

		do {
			imp.limpiar();

			System.out.println("		Votaciones		");
			System.out.println("El programa funciona de la siguiente manera: ");
			System.out.println("Primero se pediran la cantidad de candidatos y la cantidad de votantes");
			System.out.println("luego se pedira el nombre de los candidatos y finalmente se haran las votaciones");
			System.out.println("**la cantidad de candidatos no puede ser mayor o igual que la de votantes**");

			System.out.println("Porfavor ponga la cantidad de candidatos a elegir");
			lectura = new Scanner(System.in);
			candidatos = lectura.nextInt();

			System.out.println("Escriba la cantidad de votantes");
			lectura = new Scanner(System.in);
			votantes = lectura.nextInt();

			if (candidatos >= votantes) {
				System.out.println("La cantidad de candidatos excede la de votantes empiece otra vez porfavor intente de nuevo");
				continue;
			}

			System.out.println("favor de escribir uno a uno los nombres de los candidatos");

			for (int i = 0; i < candidatos; i++) {
				System.out.print("Nombre del candidato " + (i + 1) + ": ");
				String nombre = lectura.next();

				CandiVotan c = new CandiVotan();
				c.setNombre(nombre);

				imp.agregar(c);
			}

			System.out.println("HORA DE LA VOTACION");
			System.out.println("porfavor escribe el numero del candidato a elegir");

			for (int r = 0; r < votantes; r++) {

				System.out.println("=== Votación " + (r + 1) + " ===");

				List<CandiVotan> lista = imp.mostrar();

				for (int i = 0; i < lista.size(); i++) {
					System.out.println((i + 1) + ". " + lista.get(i).getNombre());
				}

				System.out.print("Seleccione el candidato: ");
				eleccion = lectura.nextInt();

				if (eleccion >= 1 && eleccion <= lista.size()) {
					imp.contar(eleccion - 1);
				} else {
					System.out.println("Opción inválida, voto no contado.");
					r--;
				}
			}

			List<CandiVotan> listaFinal = imp.mostrar();

			CandiVotan ganador = listaFinal.get(0);

			for (CandiVotan c : listaFinal) {
				if (c.getVotos() > ganador.getVotos()) {
					ganador = c;
				}
			}

			System.out.println("El ganador es: " + ganador.getNombre());
			System.out.println("Con " + ganador.getVotos() + " votos");

			int opcionSalida;

			do {
				System.out.println("\n¿Desea realizar otra votación?");
				System.out.println("1. Sí");
				System.out.println("2. Quisiera ver la lista completa de votaciones");
				System.out.println("5. Salir");

				lectura = new Scanner(System.in);
				opcionSalida = lectura.nextInt();

				if (opcionSalida == 2) {

					List<CandiVotan> listaResultados = imp.mostrar();

					System.out.println("\n=== RESULTADOS ===");
					for (int i = 0; i < listaResultados.size(); i++) {
						CandiVotan c = listaResultados.get(i);
						System.out.println((i + 1) + ". " + c.getNombre() + " - " + c.getVotos() + " votos");
					}
				}

			} while (opcionSalida != 5);

			System.out.println("Saliendo del programa...");

		} while (true);

	}
}