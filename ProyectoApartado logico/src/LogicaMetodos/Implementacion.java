package LogicaMetodos;

import java.util.ArrayList;
import java.util.List;

import Dominio.CandiVotan;
import Interface.Metodos;

public class Implementacion implements Metodos{
	
	private List<CandiVotan> lista = new ArrayList<CandiVotan>();

	@Override
	public void agregar(CandiVotan candivota) {
		// TODO Auto-generated method stub
		candivota.setVotos(0); 
		lista.add(candivota);

	}

	@Override

		public void contar(int indice) {
		// TODO Auto-generated method stub
			if (indice >= 0 && indice < lista.size()) {
				CandiVotan c = lista.get(indice);
				c.setVotos(c.getVotos() + 1);
			}
		}

	@Override
	public List<CandiVotan> mostrar() {
		// TODO Auto-generated method stub
		return lista;
	}
	public void limpiar() {
		lista.clear();
	}
}
