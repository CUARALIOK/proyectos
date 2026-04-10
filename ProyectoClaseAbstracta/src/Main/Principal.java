package Main;

import Dominio.Informatica;
import LogicaMetodos.Implementacion;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

			Informatica informatica = new Informatica(523533, "Aracely", "HP", "Java", "Oracle");
			Informatica informatica2 = new Informatica(545454, "GABRIEL","Lenovo","Java","Oracle");
			Implementacion imp = new Implementacion();
			
			//guardar
			imp.guardar(informatica);
			imp.guardar(informatica2);
			
			//mostrar
			imp.mostrar();
			
	}

}
