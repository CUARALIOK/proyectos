package Main;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import Dominio.Alumnos;
import LogicaMetodos.Implementacion;

public class Principal {
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
		Scanner lectura = null;
		
		int matricula, edad, MenuPrinc, indice;
		String nombre;
		

		Alumnos alumno;
		
		Implementacion imp = new Implementacion();
		
		do {
			
			System.out.println("\\BIENVENIDO/");
			System.out.println("1---AGREGAR");
			System.out.println("2---MOSTRAR");
			System.out.println("3---BUSCAR");
			System.out.println("4---EDITAR LA MATRICULA");
			System.out.println("5---ELIMINAR");
			System.out.println("6---SALIR");
			
			
			lectura = new Scanner (System.in);
			MenuPrinc = lectura.nextInt();
			
			switch(MenuPrinc) {
			case 1:
			    try {
			        System.out.println("matricula");
			        lectura = new Scanner(System.in);
			        matricula = lectura.nextInt();

			        System.out.println("nombre");
			        lectura = new Scanner(System.in);
			        nombre = lectura.nextLine();

			        System.out.println("edad");
			        lectura = new Scanner(System.in);
			        edad = lectura.nextInt();

			        alumno = new Alumnos();

			        alumno.setMatricula(matricula);
			        alumno.setNombre(nombre);
			        alumno.setEdad(edad);

			        imp.guardar(alumno);

			    } catch(Exception e) {
			        System.out.println("Error al guardar " + e.getMessage());
			    }
			break;
			case 2:
				if(imp.mostrar().size() >0) 
					System.out.println(imp.mostrar());
					else
						System.out.println("No hay registros");
					
				
				
				break;
			case 3:
				if(imp.mostrar().size() >0) {
					try {
						System.out.println("Ingrese el indice del registro a buscar");
						lectura = new Scanner(System.in);
						indice = lectura.nextInt();
						
						alumno = imp.buscar(indice);
						System.out.println("Se encontro" +alumno);
						
						
					}catch (Exception e) {
						System.out.println("No existe ese registro");
					}
					
				}
				else
					System.out.println("no existe ese registro");
				break;
			case 4:
				if(imp.mostrar().size() >0) {
					try {
						System.out.println("Ingrese el indice del registro a editar");
						lectura = new Scanner(System.in);
						indice = lectura.nextInt();
						
						alumno = imp.buscar(indice);
						System.out.println("Se encontro"+ alumno.getMatricula());
						
						
						
					} catch (Exception e) {
						System.out.println("No existe ese registro");
						
					}
					
				}else
					System.out.println("No hay registros");
				break;
			case 5:
				if(imp.mostrar().size() >0)
					try {
						System.out.println("Ingrese el indice del registro a eliminar");
						lectura = new Scanner(System.in);
						indice = lectura.nextInt();
						imp.eliminar(indice);
						System.out.println("Se elimino");
						
					}catch(Exception e) {
						System.out.println("No existe ese registro");
					} else
						System.out.println("No hay registros");
				break;
			}
			
		} while(MenuPrinc < 6);
		
		
		
		
		
		
		
		
	}
}
