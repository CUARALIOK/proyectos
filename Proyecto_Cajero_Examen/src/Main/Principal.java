package Main;//NO SUPE DONDE CAMBIAR ESTATUS O EN QUE PODERLO MOVER

import java.util.Scanner;

import Dominio.Clientes;
import LogicaMetodos.Implementacion;

public class Principal {

	public static void main(String[] args) {
	
	Scanner lectura = null;
	int numCuenta;
	int siguienteNumCuenta = 1;
	int saldo; 
	String nombre; 
	String correo;
	boolean estatus;
	Clientes cliente;
	Implementacion imp = new Implementacion();
	int menuPrinc;
	do {	
		System.out.println("BIENVENIDO AL CAJERO");
		System.out.println("1---CREAR USUARIO");
		System.out.println("2---INICIAR SESION");
		System.out.println("3---VER TODOS LOS USUARIOS");// solo es para ver que todos esten correctos asi que como tal no es del programa
		System.out.println("4---SALIR");

		
		lectura = new Scanner(System.in);
		menuPrinc = lectura.nextInt();
		
		switch(menuPrinc) {
		case 1:
			try {
			System.out.println("BIENVENIDL AL CAJERO");
			
			System.out.println("FAVOR DE INGRESAR NOMBRE COMPLETO");
			lectura = new Scanner(System.in);
			nombre = lectura.nextLine();
			
			System.out.println("FAVOR DE INGRESAR CORREO ELECTRONICO");
			lectura = new Scanner(System.in);
			correo = lectura.nextLine();
			
			saldo = 0;        
			estatus = true;   
			numCuenta = siguienteNumCuenta++;
			
			
			cliente = new Clientes(numCuenta, saldo, nombre, correo, estatus);
			imp.agregar(cliente);
			 System.out.println("CLIENTE AGREGADO EXITOSAMENTE!!! Tu número de cuenta es: " + numCuenta);
			} catch (Exception e) {
				System.out.println("Error al guardar");
			}
			break;
		case 2:
		    try {
		        System.out.println("Favor de ingresar su numero de cuenta:");
		        lectura = new Scanner(System.in);
		        int x = lectura.nextInt();

		        Clientes c = imp.buscar(x);

		        if (c == null) {
		            System.out.println("Cuenta no encontrada");
		        } else if (!c.isEstatus()) {
		            System.out.println("Cuenta inactiva");
		        } else {
		            System.out.println("Bienvenido " + c.getNombre());

		            int opcion;
		            boolean sesion = true;
		            do {
		                System.out.println("\n--- MENU USUARIO ---   Su saldo es:" + c.getSaldo());
		                System.out.println("1. Depositar");
		                System.out.println("2. Retirar");
		                System.out.println("3. Cerrar sesión");
		                lectura = new Scanner(System.in);
		                opcion = lectura.nextInt();

		                switch (opcion) {


		                    case 1:
		                        System.out.println("Ingrese monto a depositar:");
		                        lectura = new Scanner(System.in);
		                        int dep = lectura.nextInt();
		                        imp.depositar(c.getNumCuenta(), dep);
		                        break;

		                    case 2:
		                        System.out.println("Ingrese monto a retirar:");
		                        lectura = new Scanner(System.in);
		                        int ret = lectura.nextInt();
		                        imp.retirar(c.getNumCuenta(), ret);
		                        break;

		                    case 3:
		                        System.out.println("Sesión cerrada");
		                        break;

		                    default:
		                    	 sesion = false;
		                        System.out.println("Opción no válida");
		                }

		            } while (opcion != 4);
		        }

		    } catch (Exception e) {
		        System.out.println("Error en inicio de sesión");
		    }
		    break;
		case 3:
			if(imp.mostrar().size() >0)
			System.out.println(imp.mostrar());
			
				else
			System.out.println("No hay registros");	
			break;
		case 4:
	        System.out.println("Gracias por usar el cajero. ¡Hasta luego!");
	        System.exit(0);
	        break;

	        default:
	            System.out.println("Opción no válida. Por favor, ingresa 1, 2, 3 o 4.");
	           }
		
	}
	while (true);
		
		
	}

}
