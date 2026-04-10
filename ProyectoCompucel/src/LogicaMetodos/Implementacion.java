package LogicaMetodos;
import java.util.ArrayList;
import java.util.List;

import Dominio.Computadoras;
import Interface.Metodos;
import Interface.MetodosNuevos;
public class Implementacion implements Metodos, MetodosNuevos{
	
		private List<Computadoras> lista = new ArrayList<Computadoras>();
	@Override
	public void guardar(Computadoras computadora) {
		// TODO Auto-generated method stub
		boolean bandera = false;
		for(Computadoras comp : lista) {
			if(comp.getMarca().equalsIgnoreCase(computadora.getMarca())) {
				System.out.println("No se guardo ya existe esa marca");
				bandera = true;
				break;
			}
		}
		if(!bandera) {
			lista.add(computadora);
			System.out.println("Se guardo");
		}
	}

	@Override
	public List<Computadoras> mostrar() {
		// TODO Auto-generated method stub
		return lista;
	}

	@Override
	public Computadoras buscar(int indice) {
		// TODO Auto-generated method stub
		return lista.get(indice);
	}

	@Override
	public void editar(int indice, Computadoras computadora) {
		// TODO Auto-generated method stub
	lista.set(indice, computadora);	
	}

	@Override
	public void eliminar(int indice) {
		// TODO Auto-generated method stub
			lista.remove(indice);
	}

	@Override
	public Computadoras buscarXmar(String marca) {
	    for (Computadoras comp : lista) {
	        if (comp.getMarca().equalsIgnoreCase(marca)) {
	            return comp;
	        }
	    }
	    return null;
	
	}
	
	
	@Override
	public List<Computadoras> buscarXso(String so) {
		//algoritmo
		//neceisto so
		//recorrer la lista e ir comprando
		//agregar una nueva lista pra los registros coincidentes
		
	    List<Computadoras> listanueva = new ArrayList<>();

	    for (Computadoras c : lista) {
	        if (c.getSo().equalsIgnoreCase(so)) {
	            listanueva.add(c);
	        }
	    }

	    return listanueva;
	}

	@Override
	
	public void editarStock(String marca, Computadoras computadora) {
				
		
	    for (int i = 0; i < lista.size(); i++) {
	        if (lista.get(i).getMarca().equalsIgnoreCase(marca)) {
	            lista.set(i, computadora);
	            System.out.println("Se edito");
	            break;
	        }
	    }
	}

	@Override
	public void eliminarXmar(String marca) {
		Computadoras compuEnc = buscarXmar(marca);
		
		if(compuEnc != null) {
			lista.remove(compuEnc);
			System.out.println("Se elimino");
			
			
		}
		else
			System.out.println("Se elimino");
		
	        }
	    }
	}

	
}
