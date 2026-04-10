//GABRIEL GUSTAVO GARCIA BALCAZAR 23/03/2026
public class Libros {

	private long codigo;
	private String NombreLibro;
	private float Precio;
	private int stock;
	private String autor;
	private float año;
	//con parametros
	public Libros(long codigo, String nombreLibro, float precio, int stock, String autor, float año) {
		super();
		this.codigo = codigo;
		NombreLibro = nombreLibro;
		Precio = precio;
		this.stock = stock;
		this.autor = autor;
		this.año = año;
	}
	//vacio
	public Libros() {
		super();
	}
	@Override
	public String toString() {
		return "Libros [codigo=" + codigo + ", NombreLibro=" + NombreLibro + ", Precio=" + Precio + ", stock=" + stock
				+ ", autor=" + autor + ", año=" + año + "]";
	}
	public long getCodigo() {
		return codigo;
	}
	public void setCodigo(long codigo) {
		this.codigo = codigo;
	}
	public String getNombreLibro() {
		return NombreLibro;
	}
	public void setNombreLibro(String nombreLibro) {
		NombreLibro = nombreLibro;
	}
	public float getPrecio() {
		return Precio;
	}
	public void setPrecio(float precio) {
		Precio = precio;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
	public String getAutor() {
		return autor;
	}
	public void setAutor(String autor) {
		this.autor = autor;
	}
	public float getAño() {
		return año;
	}
	public void setAño(float año) {
		this.año = año;
	}
	
	
	
	
}
