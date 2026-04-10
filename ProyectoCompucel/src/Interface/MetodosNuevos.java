package Interface;
import java.util.List;

import Dominio.Computadoras;
public interface MetodosNuevos {
	public Computadoras buscarXmar(String marca);
	public List<Computadoras> buscarXso(String so);
	public void editarStock(String marca, Computadoras computadora);
	public void eliminarXmar(String marca);
}
