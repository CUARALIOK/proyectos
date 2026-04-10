package Interface;
import Dominio.Computadoras;
import java.util.List;
public interface Metodos {

	public abstract void guardar(Computadoras computadora);
	
	public List <Computadoras> mostrar();
	
	public Computadoras buscar(int indice);
	
	public void editar(int indice, Computadoras computadora);
	
	public void eliminar(int indice);
	
}
