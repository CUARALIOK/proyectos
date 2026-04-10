
public class Autos {

	private String marca;
	private int modelo;
	private double precio;
	private boolean estatus;
	public Autos(String marca, int modelo, double precio, boolean estatus) {
		super();
		this.marca = marca;
		this.modelo = modelo;
		this.precio = precio;
		this.estatus = estatus;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public int getModelo() {
		return modelo;
	}
	public void setModelo(int modelo) {
		this.modelo = modelo;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	public boolean isEstatus() {
		return estatus;
	}
	public void setEstatus(boolean estatus) {
		this.estatus = estatus;
	}
	
	
	
	
}
