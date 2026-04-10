package LogicaMetodos;
import java.util.HashMap;
import Dominio.Provedores;
import Interface.Metodos;

public class Implementacion implements Metodos{
	private HashMap<String, Provedores> registroHash = new HashMap<String, Provedores>();

	@Override
	public void guardar(Provedores provedor) {
		// TODO Auto-generated method stub
		registroHash.put(provedor.getNombre(), provedor);
	}

	@Override
	public void mostrar() {
	    if (registroHash.isEmpty()) {
	        System.out.println("No hay proveedores registrados");
	    } else {
	        for (Provedores p : registroHash.values()) {
	            System.out.println(p);
	        }
	        
	    }
	}

	@Override
	public Provedores buscar(String nombre) {
		// TODO Auto-generated method stub
		return registroHash.get(nombre);	}

	@Override
	public void editar(Provedores provedor) {
		// TODO Auto-generated method stub
		registroHash.put(provedor.getNombre(), provedor);

	}

	@Override
	public void eliminar(String nombre) {
		// TODO Auto-generated method stub
		registroHash.remove(nombre);	

	}
}
