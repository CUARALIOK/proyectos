package Dominio;

import java.util.Objects;

public class CandiVotan {
	
	public String nombre;
	public int votos;

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getVotos() {
		return votos;
	}

	public void setVotos(int votos) {
		this.votos = votos;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		CandiVotan other = (CandiVotan) obj;
		return Objects.equals(nombre, other.nombre);
	}

	@Override
	public String toString() {
		return "CandiVotan [nombre=" + nombre + ", votos=" + votos + "]";
	}
}