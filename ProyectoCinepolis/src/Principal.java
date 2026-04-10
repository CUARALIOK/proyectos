//GABRIEL GUSTAVO GARCIA BALCAZAR
import java.util.ArrayList;
import java.util.List;
import java.time.LocalTime;

public class Principal {
public static void main(String[]args) {

	
	Peliculas peli1 = new Peliculas("Avatar",LocalTime.parse("12:30") , 60, 3);
	Peliculas peli2 = new Peliculas("MarioBros",LocalTime.parse("20:45") , 60, 6);
	Peliculas peli3 = new Peliculas("El señor de los anillos",LocalTime.parse("19:00") , 60, 1);
	Peliculas peli4 = new Peliculas("Avengers",LocalTime.parse("17:15") , 60, 5);
	List<Peliculas> cartelera = new ArrayList<Peliculas>();
	cartelera.add(peli1);
	cartelera.add(peli2);
	cartelera.add(peli3);
	cartelera.add(peli4);
	System.out.println(cartelera);
	
	Peliculas disponibles = null;
	disponibles= cartelera.get(1);
	System.out.println("estan disponibles:" + disponibles);
	
	disponibles = cartelera.get(2);
	System.out.println("se encontro para editar horario" + disponibles.getNombre());
	
	
	disponibles.setSala(2);
	disponibles.setPrecio(65);
	
	System.out.println("Datos actualizados");
	System.out.println("cartelera");
	
	System.out.println("Se cambio la sala: " + disponibles.getNombre());

	cartelera.remove(0);

	System.out.println("Lista actualizada despues de la eliminacion");
	System.out.println(cartelera);
			
	
	
	
}

	
	
	
}
