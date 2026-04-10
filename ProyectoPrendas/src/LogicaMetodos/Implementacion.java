package LogicaMetodos;
import java.util.ArrayList;
import java.util.List;

import Dominio.Ropa;
import Interface.Metodos;
public class Implementacion  implements Metodos{

	private List<Ropa> lista = new ArrayList<Ropa>();
	
	@Override
	public void guardar(Ropa ropas) {
		// TODO Auto-generated method stub
	lista.add(ropas);	
	}

	@Override
	public List<Ropa> mostrar() {
		// TODO Auto-generated method stub
		List<Ropa> listaNueva = lista;
			
		return listaNueva;
	
	}

	@Override
	public Ropa buscar(int indice) {
		// TODO Auto-generated method stub

		Ropa ropasEn = lista.get(indice);
		return ropasEn;
	}

	@Override
	public void editar(int indice, Ropa ropa) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminar(int indice) {
		// TODO Auto-generated method stub
		
	}

}
