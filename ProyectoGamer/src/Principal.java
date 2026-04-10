import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
//GABRIEL GUSTAVO GARCIA BALCAZAR
public class Principal {
	public static void main(String[] args) {
		
		Scanner lectura = null;
				String consola, marca;
				float costo;
				int stock, menuPrinc, subMenu, Indice;
				boolean online;
		
		VideoJuegos VidJueg = null;
		
		List<VideoJuegos> lista = new ArrayList<VideoJuegos>();
		do {
		System.out.println("SISTEMA DE VIDEOJUEGOS");
		System.out.println("1---ALTA");
		System.out.println("2---MOSTRAR");
		System.out.println("3---BUSCAR");
		System.out.println("4---EDITAR");
		System.out.println("ELIMINAR");
		System.out.println("SALIR");
		lectura = new Scanner(System.in);
		menuPrinc = lectura.nextInt();
		
		switch (menuPrinc) {
		case 1:
			try {
				System.out.println("Ingresa la marca");
				lectura = new Scanner(System.in);
				marca = lectura.nextLine();
				System.out.println("Ingresa la consola");
				lectura = new Scanner(System.in);
				consola = lectura.nextLine();
				System.out.println("Ingresa el costo");
				lectura = new Scanner(System.in);
				costo = lectura.nextFloat();
				System.out.println("Ingresa la stock");
				lectura = new Scanner(System.in);
				stock = lectura.nextInt();
				System.out.println("Ingresa si es online (si/no):");
				lectura.nextLine(); // limpiar buffer
				String respuesta = lectura.nextLine();

				online = respuesta.equalsIgnoreCase("si");
				
				VidJueg = new VideoJuegos(consola, costo, marca, stock, online);
				
				lista.add(VidJueg);
				System.out.println("dato guardado");
			} catch (Exception e) 
			{
				System.out.println("error al guardar"+ e.getLocalizedMessage());
				
			}
			break;
		case 2:
			if(lista.size()>0)
				System.out.println(lista);
			else
				System.out.println("no hay registros en la lista");
			break;
		case 3:
			if(lista.size() >0) {
				try {
					System.out.println("Ingresa el indice del registro buscar");
					lectura = new Scanner(System.in);
					Indice = lectura.nextInt();
					
					VidJueg = lista.get(Indice);
					System.out.println("Se encontro el registro" + VidJueg);
					
					
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("Error no existe el indice");
				}
			}
			else
				System.out.println("Error no existe ese indice");
			
			break;
		case 4:
			if(lista.size() >0)
				try {
					System.out.println("Ingresa el indice del registro para editar");
					lectura = new Scanner(System.in);
					Indice = lectura.nextInt();
					
					VidJueg = lista.get(Indice);
					System.out.println("Se encontro el registro para ediar"+ VidJueg);
					do {
						System.out.println("SUBMENU PARA EDITAR");
						System.out.println("1---MARCA");
						System.out.println("2---COSTO");
						System.out.println("3---REGRESAR");
						lectura = new Scanner(System.in);
						subMenu = lectura.nextInt();
						
						switch (subMenu) {
						case 1:
								System.out.println("Ingresa la nueva marca");
								lectura = new Scanner(System.in);
								marca = lectura.nextLine();
								
								VidJueg.setMarca(marca);
								System.out.println(System.in);
								break;
						case 2:
								System.out.println("Ingresa el nuevo costo");
								lectura = new Scanner(System.in);
								costo = lectura.nextFloat();
						
								VidJueg.setCosto(costo);
								System.out.println("Se edito");
								break;
						case 3:
							break;
						
						}
								
						}while(subMenu <3);
					}
				 catch (Exception e) {
					// TODO: handle exception
					System.out.println("Error no existe es indice");
				}
		else System.out.println("Error no existe ese indice");
			break;
		case 5:
				try {
					System.out.println("Ingresa el indice del reistro a eliminar");
					lectura = new Scanner(System.in);
					Indice = lectura.nextInt();
					
					lista.remove(Indice);
					System.out.println("Se elimino");
					
					
				
				}catch(Exception e) {
					System.out.println("Error no existe ese registro");
					
				}
			
			break;
		default:
			break;
		}
		} while(menuPrinc <6);
		
		
	}
	

}
