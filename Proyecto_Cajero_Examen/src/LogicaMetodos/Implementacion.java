package LogicaMetodos;

import java.util.ArrayList;
import java.util.List;

import Dominio.Clientes;
import Interface.Metodos;

	public class Implementacion implements Metodos{
		private List<Clientes> lista = new ArrayList<Clientes>();

		@Override
		public void agregar(Clientes cliente) {
			// TODO Auto-generated method stub
			lista.add(cliente);
		}

		@Override
		public List<Clientes> mostrar() {
			// TODO Auto-generated method stub
			return lista;
		}

	
		@Override
		public Clientes buscar(int numCuenta) {
			// TODO Auto-generated method stub
			for(Clientes c : lista) {
		        if(c.getNumCuenta() == numCuenta) {
		            return c;
		        }
		    }
		    return null;
		}
		

		@Override
		public void depositar(int numCuenta, int monto) {
		    Clientes c = buscar(numCuenta);

		    if (c == null) {
		        System.out.println("Cuenta no encontrada");
		        return;
		    }

		    if (!c.isEstatus()) {
		        System.out.println("Cuenta inactiva");
		        return;
		    }

		    if (monto <= 0) {
		        System.out.println("Monto inválido");
		        return;
		    }

		    c.setSaldo(c.getSaldo() + monto);
		}
	

		@Override
		public void retirar(int numCuenta, int monto) {

		    Clientes c = buscar(numCuenta);

		    if (c == null) {
		        System.out.println("Cuenta no encontrada");
		        return;
		    }

		    if (!c.isEstatus()) {
		        System.out.println("Cuenta inactiva");
		        return;
		    }

		    if (monto <= 0) {
		        System.out.println("Monto inválido");
		        return;
		    }

		    if (c.getSaldo() >= monto) {
		        c.setSaldo(c.getSaldo() - monto);
		        System.out.println("Retiro exitoso");
		    } else {
		        System.out.println("Saldo insuficiente");
		    }
		}

		@Override
		public void cambiarEstatus(Clientes c, boolean activo) {
		    c.setEstatus(activo);
		}
	}
	
	

