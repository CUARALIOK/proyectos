package Main;
import java.util.Scanner;

import Dominio.Empleados;
import LogicaMetodos.Implementacion;
public class Principal {
public static void main(String[] args) {
	Scanner lectura = null;
	String nombre;
	float sueldo;
	char sexo;
	int menuPri;
	
	System.out.println("Hola mundo");
	System.out.println("tienes un" + 100);
	Empleados empleado;
	Implementacion imp = new Implementacion();
	do {
		System.out.println("");
		System.out.println("");
		System.out.println("");
		System.out.println("");
		System.out.println("");
		System.out.println("");
		System.out.println("");
		
		lectura = new Scanner(System.in);
		menuPri = lectura.nextInt();
		
	} while (menuPri<6);
}
}
