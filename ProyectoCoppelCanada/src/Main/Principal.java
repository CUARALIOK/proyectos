package Main;
import Dominio.Zapatos;
import LogicaMetodos.Implementacion;
public class Principal {

		public static void main(String[] args) {
			
			Zapatos zapato1 = new Zapatos("Flexi", 27.5f, "Formal", 2000);
			Zapatos zapato2 = new Zapatos("Addidas", 26.5f, "Deporte", 1800);
			Zapatos zapato3 = new Zapatos("Nike", 25, "Moda", 2600);
			
			//Ocupar los metodos que realizamos
			
			//Realizar la instancia de clase -- creando -- ya tenemos acceso a todo lo que tena la clase
			Implementacion imp = new Implementacion();
			
			//uardar
			imp.guardar(zapato1);
			imp.guardar(zapato2);
			imp.guardar(zapato3);
			
			//mostrar
			System.out.println(imp.mostrar());
			
			//Buscar
			Zapatos ZapatoEncontrad =imp.buscar(1);
		
			System.out.println("Se encontro "+ZapatoEncontrad);
			
			
			//Editar  --- primero hay que buscar
			//actualizando el objeto
			ZapatoEncontrad.setTipo("Moda");
			ZapatoEncontrad.setMalla(26);
			
			
			//Mostrar
			System.out.println("Datos actualizados");
			System.out.println(imp.mostrar());
			
			//eliminar
			imp.eliminar(0);
			//mostrar
			System.out.println("Datos actualizados despues de la eliminacion");
			System.out.println(imp.mostrar());
		}
}
