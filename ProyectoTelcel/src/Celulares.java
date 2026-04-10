
public class Celulares {
private String marca;
private String compañia;
private float precio;
private int stock;
public Celulares(String marca, String compañia, float precio, int stock) {
	
	this.marca = marca;
	this.compañia = compañia;
	this.precio = precio;
	this.stock = stock;
}
@Override
public String toString() {
	return "Celulares [marca=" + marca + ", compañia=" + compañia + ", precio=" + precio + ", stock=" + stock + "]";
}
public String getMarca() {
	return marca;
}
public void setMarca(String marca) {
	this.marca = marca;
}
public String getCompañia() {
	return compañia;
}
public void setCompañia(String compañia) {
	this.compañia = compañia;
}
public float getPrecio() {
	return precio;
}
public void setPrecio(float precio) {
	this.precio = precio;
}
public int getStock() {
	return stock;
}
public void setStock(int stock) {
	this.stock = stock;
}


}
