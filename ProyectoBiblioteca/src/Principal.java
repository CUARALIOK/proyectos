//GABRIEL GUSTAVO GARCIA BALCAZAR 23/03/2026

public class Principal {

	public static void main(String[] args) {
		Libros libro1 = new Libros();
		 libro1.setCodigo(1001);
	        libro1.setNombreLibro("El principito");
	        libro1.setPrecio(150);
	        libro1.setStock(10);
	        libro1.setAutor("Antoine de Saint");
	        libro1.setAño(1943);
	        System.out.println("Los datos del libro uno son:");
	        System.out.println("Nombre: " + libro1.getNombreLibro());
	        System.out.println("Código: " + libro1.getCodigo());
	        System.out.println("Precio: " + libro1.getPrecio());
	        System.out.println("Stock: " + libro1.getStock());
	        System.out.println("Autor: " + libro1.getAutor());
	        System.out.println("Año: " + libro1.getAño());

	}

}
