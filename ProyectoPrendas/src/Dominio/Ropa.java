package Dominio;

public class Ropa {
	private String Playera;
	private String Pantalon;
	private String Sueter;
	private String Shorts;
	public Ropa(String playera, String pantalon, String sueter, String shorts) {

		Playera = playera;
		Pantalon = pantalon;
		Sueter = sueter;
		Shorts = shorts;
	}
	@Override
	public String toString() {
		return "Ropa [Playera=" + Playera + ", Pantalon=" + Pantalon + ", Sueter=" + Sueter + ", Shorts=" + Shorts
				+ "]\n";
		
	}
	public void setPlayera(String playera) {
		Playera = playera;
	}
	public void setPantalon(String pantalon) {
		Pantalon = pantalon;
	}
	public void setSueter(String sueter) {
		Sueter = sueter;
	}
	public void setShorts(String shorts) {
		Shorts = shorts;
	}
	
	
}
