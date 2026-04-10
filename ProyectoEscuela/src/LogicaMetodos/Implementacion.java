package LogicaMetodos;
import java.util.List;
import java.util.ArrayList;
import Dominio.Alumnos;
import Interface.Metodos;

public class Implementacion implements Metodos{
	
	private List<Alumnos> lista = new ArrayList<Alumnos>();
	@Override
	public void guardar(Alumnos alumno) {
		// TODO Auto-generated method stub
		lista.add(alumno);
		
	}

	@Override
	public List<Alumnos> mostrar() {
		// TODO Auto-generated method stub
		List<Alumnos> listaNueva = lista;
		return listaNueva;
		
	}

	@Override
	public Alumnos buscar(int indice) {

		Alumnos alumnoEn =lista.get(indice);
		return alumnoEn;
	}

	@Override
	public void editar(int indice, Alumnos alumno) {
		// TODO Auto-generated method stub
		lista.set(indice, alumno);
	}

	@Override
	public void eliminar(int indice) {
		// TODO Auto-generated method stub
		lista.remove(indice);
	}


	
}
