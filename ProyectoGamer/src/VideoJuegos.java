//GABRIEL GUSTAVO GARCIA BALCAZAR

public class VideoJuegos {

	private String consola;
	private float costo;
	private String marca;
	private int stock;
	private boolean online;
	public VideoJuegos(String consola, float costo, String marca, int stock, boolean online) {
		this.consola = consola;
		this.costo = costo;
		this.marca = marca;
		this.stock = stock;
		this.online = online;
	}
	@Override
	public String toString() {
		return "VideoJuegos [consola=" + consola + ", costo=" + costo + ", marca=" + marca + ", stock=" + stock
				+ ", online=" + online + "]";
	}
	public String getConsola() {
		return consola;
	}
	public void setConsola(String consola) {
		this.consola = consola;
	}
	public float getCosto() {
		return costo;
	}
	public void setCosto(float costo) {
		this.costo = costo;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
	public boolean isOnline() {
		return online;
	}
	public void setOnline(boolean online) {
		this.online = online;
	}
	
	
}
