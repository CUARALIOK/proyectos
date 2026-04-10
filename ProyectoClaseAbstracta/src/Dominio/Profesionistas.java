package Dominio;

//abstract class--- no se puede instanciar solamente heredar
//superclase --- surgen las subClases
public class Profesionistas {

	private long cedula;
	private String nombreProf;
	public Profesionistas(long cedula, String nombreProf) {
		
		this.cedula = cedula;
		this.nombreProf = nombreProf;
	}
	public long getCedula() {
		return cedula;
	}
	public void setCedula(long cedula) {
		this.cedula = cedula;
	}
	public String getNombreProf() {
		return nombreProf;
	}
	public void setNombreProf(String nombreProf) {
		this.nombreProf = nombreProf;
	}
	
}
