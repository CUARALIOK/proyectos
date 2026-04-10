package Interface;

import java.util.List;

import Dominio.Zapatos;

public interface Metodos {

	//Metodos
	//procedimientos no tiene valor de rotorno
	//modificadorAcceso void nomreProced(paramentros o argumentos -- valores entrada)
	//funciones simpere vana tener valor de retorno
	//modificadoracceso tipoRetorno nombreFun(paramentros o arumentos -- valores entrada)
	
	//Declarar los metodos del crud basico en unalista
	void guardar(Zapatos zapato);
	
	
	public List<Zapatos> mostrar();
	
	public Zapatos buscar(int indice);
	
	public void editar(int indice, Zapatos zapato);
	
	public void eliminar(int indice);
}
