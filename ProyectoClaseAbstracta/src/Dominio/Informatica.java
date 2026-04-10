package Dominio;
//extends significa herencia
public class Informatica extends Profesionistas{

	private String pc;
	private String lenguajes;
	private String gestores;
	public Informatica(long cedula, String nombreProf, String pc, String lenguajes, String gestores) {
		super(cedula, nombreProf); //Estos atributos vienen de la clse abstracta
		this.pc = pc;
		this.lenguajes = lenguajes;
		this.gestores = gestores;
	}
	@Override
	public String toString() {
		return "Informatica [getCedula()=" + getCedula() + ", getNombreProf()=" + getNombreProf() + ", pc=" + pc
				+ ", lenguajes=" + lenguajes + ", gestores=" + gestores + "]\n";
	}
	public String getPc() {
		return pc;
	}
	public void setPc(String pc) {
		this.pc = pc;
	}
	public String getLenguajes() {
		return lenguajes;
	}
	public void setLenguajes(String lenguajes) {
		this.lenguajes = lenguajes;
	}
	public String getGestores() {
		return gestores;
	}
	public void setGestores(String gestores) {
		this.gestores = gestores;
	}
	
	
}
