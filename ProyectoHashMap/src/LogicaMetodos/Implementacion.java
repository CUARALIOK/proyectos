package LogicaMetodos;
import java.util.HashMap;
import Dominio.Empleados;
import Interface.Metodos;

public class Implementacion implements Metodos {

	private HashMap<String, Empleados> registroHash = new HashMap<String, Empleados>();
	
	
	@Override
	public void guardar(Empleados empleado) {
		// TODO Auto-generated method stub
		registroHash.put(empleado.getNombre(), empleado);
		
		
	}

	@Override
	public void mostrar() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Empleados buscar(String nombre) {
		// TODO Auto-generated method stub
		return registroHash.get(nombre);
	}

	@Override
	public void editar(Empleados empleado) {
		// TODO Auto-generated method stub
		registroHash.put(empleado.getNombre(), empleado);
	}

	@Override
	public void eliminar(String nombre) {
		// TODO Auto-generated method stub
	registroHash.remove(nombre);	
	}

}
