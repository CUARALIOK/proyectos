package Interface;
import Dominio.Provedores;

public interface Metodos{

	public void guardar(Provedores provedor);
	public void mostrar();
	public Provedores buscar(String nombre);
	public void editar(Provedores provedor);
	public void eliminar(String nombre);
	
}