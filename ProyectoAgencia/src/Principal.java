import java.util.ArrayList;
import java.util.List;

public class Principal {
	
public static void main(String[]args) {
	
	
	
	Autos auto1 = new Autos("Toyota", 2025, 450000, true);
	Autos auto2 = new Autos("Nissan", 2024, 180000, true);
	Autos auto3 = new Autos("Chevrolet", 2000, 1, false);
//Declarar lista
	List<Autos> registrosList = new ArrayList<Autos>();

//Metodos del crud
	//Aregar elementos a la lisa.add
	registrosList.add(auto1);
	registrosList.add(auto2);
	registrosList.add(auto3);
	//Mostrar
	System.out.println(registrosList);

	Autos autoEncontrado = null;
	
	//Buscar elementos dentro de la lista .get(indice)
	autoEncontrado= registrosList.get(1);
	System.out.println("Se encontro el registro" + autoEncontrado);
	
	//Editar --- primero hay que buscar
	autoEncontrado = registrosList.get(2);
	System.out.println("Se encontro el registro para editar "+ autoEncontrado.getMarca());

	//actualizacion
	autoEncontrado.setPrecio(450000.50);
	autoEncontrado.setEstatus(true);

	//Mostrar registros
	System.out.println("Datos actualizados");
	System.out.println(registrosList);	
	
	
	//Buscar
	System.out.println("Se elimino la marca"+registrosList.get(0).getMarca());
	//Eliminar elemenos de la lista.remove
	registrosList.remove(0);
	//Mostrar
	System.out.println("Lista actualizada despues de la eliminacion");
	System.out.println(registrosList);

	
}




}
