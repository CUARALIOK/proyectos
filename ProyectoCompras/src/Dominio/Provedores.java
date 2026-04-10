package Dominio;

public class Provedores {
public String nombre;
public int numCel;
public String direccion;
@Override
public String toString() {
	return "Provedores [nombre=" + nombre + ", numCel=" + numCel + ", direccion=" + direccion + "]\n";
	
}

public String getNombre() {
	return nombre;
}
public void setNombre(String nombre) {
	this.nombre = nombre;
}
public int getNumCel() {
	return numCel;
}
public void setNumCel(int numCel) {
	this.numCel = numCel;
}
public String getDireccion() {
	return direccion;
}
public void setDireccion(String direccion) {
	this.direccion = direccion;
}
}
