package LogicaMetodos;

import java.util.HashMap;

import Dominio.Informatica;
import Interface.Metodos;

public class Implementacion implements Metodos{

	private HashMap<Long, Informatica> registros = new HashMap<Long, Informatica>();
	
	@Override
	public void guardar(Informatica informatica) {
		// TODO Auto-generated method stub
		registros.put(informatica.getCedula(), informatica);
	}

	@Override
	public void mostrar() {
		// TODO Auto-generated method stub
		System.out.println(registros);
	}

	@Override
	public Informatica buscar(long cedula) {
		// TODO Auto-generated method stub
		return registros.get(cedula);
	}

	@Override
	public void editar(Informatica informatica) {
		// TODO Auto-generated method stub
		registros.put(informatica.getCedula(), informatica);
	}

	@Override
	public void eliminar(long cedula) {
		// TODO Auto-generated method stub
		registros.remove(cedula);
	}

	
	
}
