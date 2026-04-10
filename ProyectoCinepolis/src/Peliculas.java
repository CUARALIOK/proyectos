//GABRIEL GUSTAVO GARCIA BALCAZAR

import java.time.LocalTime;
public class Peliculas {

	private String Nombre;
	private LocalTime hora;
	private double precio;
	private int sala;
	
	
	public Peliculas(String nombre, LocalTime hora, double precio, int sala) {
		
		Nombre = nombre;
		this.hora = hora;
		this.precio = precio;
		this.sala = sala;
	}


	@Override
	public String toString() {
		return "Peliculas [Nombre=" + Nombre + ", hora=" + hora + ", precio=" + precio + ", sala=" + sala + "]\n";
	}


	public String getNombre() {
		return Nombre;
	}


	public void setNombre(String nombre) {
		Nombre = nombre;
	}


	public LocalTime getHora() {
		return hora;
	}


	public void setHora(LocalTime hora) {
		this.hora = hora;
	}


	public double getPrecio() {
		return precio;
	}


	public void setPrecio(double precio) {
		this.precio = precio;
	}


	public int getSala() {
		return sala;
	}


	public void setSala(int sala) {
		this.sala = sala;
	}
	
	
	
	
	
}
