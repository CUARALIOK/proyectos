package Interface;
import java.util.List;
import Dominio.Alumnos;
public interface Metodos {

	public void guardar(Alumnos alumno);
	
	public List<Alumnos> mostrar();
	
	public Alumnos buscar(int indice);
	
	public void editar(int indice, Alumnos alumno);
	
	public void eliminar(int indice);
	
	
}
