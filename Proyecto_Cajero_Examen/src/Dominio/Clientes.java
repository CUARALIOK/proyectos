package Dominio;

public class Clientes {
	private int numCuenta;
	private int saldo; 
	private String nombre; 
	private String correo;
	private boolean estatus;
	@Override
	public String toString() {
		return "Clientes [numCuenta=" + numCuenta + ", saldo=" + saldo + ", nombre=" + nombre + ", correo=" + correo
				+ ", estatus=" + estatus + "]\n";
	}
	public Clientes(int numCuenta, int saldo, String nombre, String correo, boolean estatus) {
		
		this.numCuenta = numCuenta;
		this.saldo = saldo;
		this.nombre = nombre;
		this.correo = correo;
		this.estatus = estatus;
	}
	public int getNumCuenta() {
		return numCuenta;
	}
	public void setNumCuenta(int numCuenta) {
		this.numCuenta = numCuenta;
	}
	public int getSaldo() {
		return saldo;
	}
	public void setSaldo(int saldo) {
		this.saldo = saldo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public boolean isEstatus() {
		return estatus;
	}
	public void setEstatus(boolean estatus) {
		this.estatus = estatus;
	}

	
	
}
