package Dominio;

public class Zapatos {
	private String marca;
	private float malla;
	private String tipo;
	private int stock;
	public Zapatos(String string, float f, String string2, int i) {
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Zapatos [marca=" + marca + ", malla=" + malla + ", tipo=" + tipo + ", stock=" + stock + "]";
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public float getMalla() {
		return malla;
	}
	public void setMalla(float malla) {
		this.malla = malla;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
	
	
}
