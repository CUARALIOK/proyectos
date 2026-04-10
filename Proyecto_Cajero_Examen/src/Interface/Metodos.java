package Interface;

import java.util.List;

import Dominio.Clientes;

public interface Metodos {
    public void agregar(Clientes cliente);
    public List<Clientes> mostrar();
    public Clientes buscar(int numCuenta);
    public void depositar(int numCuenta, int monto);
    public void retirar(int numCuenta, int monto);
    public void cambiarEstatus(Clientes cliente, boolean activo);
}