package Dominio;

import java.util.Objects;

public class Alumnos {

	private int matricula;
	private String nombre;
	private int edad;
	@Override
	public int hashCode() {
		return Objects.hash(edad, matricula, nombre);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Alumnos other = (Alumnos) obj;
		return edad == other.edad && matricula == other.matricula && Objects.equals(nombre, other.nombre);
	}
	@Override
	public String toString() {
		return "Alumnos [matricula=" + matricula + ", nombre=" + nombre + ", edad=" + edad + "]\n";
	}
	public int getMatricula() {
		return matricula;
	}
	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	
	
	
	
	}


