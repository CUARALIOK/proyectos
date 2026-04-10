import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Principal {

	public static void main(String[] args) {
		
		
		Scanner lectura = null;
		
		String marca, compañia;
		float precio;
		int stock, menuPrinc, subMenu, Indice;
		
		Celulares celular = null;
		
		List<Celulares> lista = new ArrayList<Celulares>();
		
		
		do {
			System.out.println("BIENVENIDO AL SISTEMA DE TELCEL");
			System.out.println("1--ALTA");
			System.out.println("2--MOSTRAR");
			System.out.println("3--BUSCAR");
			System.out.println("4--EDITAR");
			System.out.println("5--ELIMINAR");
			System.out.println("6---BUSCAR POR MARCA");
			System.out.println("7---BUSCAR POR COMPAÑIA");
			System.out.println("8---CALCULAR EL TOTAL DE DINERO INVERTIDO");
			System.out.println("9---ELIMINAR BUSCANDO POR MARCA");
			System.out.println("10---SALIR");
			lectura = new Scanner(System.in);
			menuPrinc = lectura.nextInt();
			
			switch (menuPrinc) {
			case 1:
				try {
					System.out.println("Ingresa la marca");
					lectura = new Scanner(System.in);
					marca = lectura.nextLine();
					
					System.out.println("Ingresa la compañia");
					lectura = new Scanner(System.in);
					compañia = lectura.nextLine();
					
					System.out.println("Ingresa el precio");
					lectura =new Scanner(System.in);
					precio = lectura.nextFloat();
					
					System.out.println("Inresa el stock");
					lectura = new Scanner(System.in);
					stock = lectura.nextInt();
					
					celular = new Celulares(marca, compañia, precio, stock);
					
					lista.add(celular);
					System.out.println("dato guardado");
					
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("Error al guardar" + e.getMessage());
				}
				break;
			case 2:
				if(lista.size() >0) 
					System.out.println(lista);
				else
					System.out.println("no hay reistros en la lista");
				break;
			case 3:
				if(lista.size() > 0) {
					try {
						System.out.println("Ingresa el indice del registro buscar");
						lectura = new Scanner(System.in);
						Indice = lectura.nextInt();
						
						celular = lista.get(Indice);
						System.out.println("Se encontro el registro"+ celular);
						
					} catch(Exception e) {
						System.out.println("Error no existe es indice");
					}
				}
				else
					System.out.println("Error no existe ese indice");
				break;
			case 4:
				if(lista.size() > 0) {
					try {
						System.out.println("Ingresa el indice del registro a editar");
						lectura = new Scanner(System.in);
						Indice = lectura.nextInt();
						
						celular = lista.get(Indice);
						System.out.println("Se encontro el registro para editar"+ celular);
						do {
							System.out.println("SUBMENU PARA EDITAR");
							System.out.println("1---COMPAÑIA");
							System.out.println("2---PRECIO");
							System.out.println("3---REGRESAR");
							
							lectura = new Scanner(System.in);
							subMenu = lectura.nextInt();
							
							switch (subMenu) {
							case 1:
								System.out.println("Ingresa la nueva compañia");
								lectura = new Scanner(System.in);
								compañia = lectura.nextLine();
								
								celular.setCompañia(compañia);
								System.out.println("Se edito");
								break;
							case 2:
								System.out.println("Ingresa el nueo precio");
								lectura = new Scanner(System.in);
								precio = lectura.nextFloat();
								
								celular.setPrecio(precio);
								System.out.println("Se edito");
								break;
							case 3:
								break;
							}
							
						} while(subMenu < 3);
					} catch(Exception e) {
						System.out.println("Error no existe es indice");
					}
				}
				else
					System.out.println("Error no existe ese indice");
				break;
				
			case 5:
				try {
					System.out.println("Inrgesa el indice del registro a eliminar");
					lectura = new Scanner(System.in);
					Indice = lectura.nextInt();
					
					lista.remove(Indice);
					System.out.println("Se elimino");
					
				} catch(Exception e) {
					System.out.println("Error no existe ese registro");
					
				}
				
				break;
			case 6:
				if(lista.size()>0) {
				System.out.println("Ingresa la marca a buscar");
				lectura = new Scanner(System.in);
				marca = lectura.nextLine();
				
				boolean bandera = false;
				for (Celulares cel : lista) {
					if(marca.equalsIgnoreCase(cel.getMarca())) {
						System.out.println(cel);
						bandera = true;
						System.out.println(cel);
						break;
					}else
						System.out.println("No hay registros de esa marca");
					
				}
				 	if (bandera == false)
				 		System.out.println("no existe ese registro");
				}else 
					System.out.println("No hay registros para buscar");
				break;
			case 7:
				if(lista.size()>0) {
					System.out.println("Ignresa la compañia a buscar");
					lectura = new Scanner(System.in);
					compañia = lectura.nextLine();
					
					boolean bandera = false;
					for (Celulares cel : lista) {
						if(compañia.equalsIgnoreCase(cel.getCompañia())) {
							System.out.println(cel);
							bandera = true;
							System.out.println(cel);
							break;
						}else
							System.out.println("No hay registros de esa compañia");
						
					}
					 	if (bandera == false)
					 		System.out.println("no existe ese registro");
					}else 
						System.out.println("No hay registros para buscar");
					break;
				
			case 8:
				float resultado = 0;
				for(int i = 0; i <lista.size(); i++)
				{
					resultado += (lista.get(i).getPrecio() * lista.get(i).getStock());
				System.out.println("El total de dinero invertido es " + resultado);	
				}
				
				break;
			case 9:
				
				try {
					System.out.println("Ingresa la marca del registro a eliminar");
					lectura = new Scanner(System.in);
					marca = lectura.nextLine();

					boolean encontrado = false;
					for (int i = 0; i < lista.size(); i++) {
						if(lista.get(i).getMarca().equalsIgnoreCase(marca)) {
							System.out.println("Registro encontrado:"+lista.get(i));
							encontrado = true;
							
							try {
								System.out.println("Inrgesa el indice del registro a eliminar");
								lectura = new Scanner(System.in);
								Indice = lectura.nextInt();
								
								lista.remove(Indice);
								System.out.println("Se elimino");
								
							} catch(Exception e) {
								System.out.println("Error no existe ese registro");
								
							}
						}
					
						

					}
					if (encontrado == false)
				 		System.out.println("no existe ese registro");
					
				} catch(Exception e) {
					System.out.println("Error no existe ese registro");
					
				}
				break;
			case 10:
				break;
			

			default:
				break;
			}
			
		}while(menuPrinc <10);
		
		
	}
}
