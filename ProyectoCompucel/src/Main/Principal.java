package Main;

import java.util.List;
import java.util.Scanner;

import Dominio.Computadoras;
import LogicaMetodos.Implementacion;

public class Principal {

    public static void main(String[] args) {

        Scanner lectura = null;
        String marca;
        float precio;
        int stock, menuPrinc, indice;
        String so;

        Computadoras computadora;

        Implementacion imp = new Implementacion();
        do {
            System.out.println("\\BIENVENIDO/");
            System.out.println("1---AGREGAR");
            System.out.println("2---MOSTRAR");
            System.out.println("3---BUSCAR");
            System.out.println("4---EDITAR EL PRECIO");
            System.out.println("5---ELIMINAR");
            System.out.println("6---BUSCAR POR MARCA");
            System.out.println("7---BUSCAR POR SO");
            System.out.println("8---EDITAR STOCK BUSCANDO POR MARCA ");
            System.out.println("9---ELIMINAR BUSCANDO POR MARCA");
            System.out.println("10---SALIR");

            lectura = new Scanner(System.in);
            menuPrinc = lectura.nextInt();

            switch (menuPrinc) {
                case 1: {
                    try {
                        System.out.println("Ingrese la marca:");
                        lectura = new Scanner(System.in);
                        marca = lectura.nextLine();

                        System.out.println("Ingrese el precio:");
                        lectura = new Scanner(System.in);
                        precio = lectura.nextFloat();

                        System.out.println("Ingrese el stock:");
                        lectura = new Scanner(System.in);
                        stock = lectura.nextInt();
                        lectura.nextLine(); // Limpiar buffer

                        System.out.println("Ingrese el sistema operativo:");
                        lectura = new Scanner(System.in);
                        so = lectura.nextLine();

                        computadora = new Computadoras(marca, precio, stock, so);
                        imp.guardar(computadora);

                    } catch (Exception e) {
                        System.out.println("Error al guardar: " + e.getMessage());
                    }
                    break;
                }
                case 2: {
                    if (imp.mostrar().size() > 0)
                        System.out.println(imp.mostrar());
                    else
                        System.out.println("No hay registros");
                    break;
                }
                case 3: {
                    if (imp.mostrar().size() > 0) {
                        try {
                            System.out.println("Ingrese el indice del registro a buscar");
                            lectura = new Scanner(System.in);
                            indice = lectura.nextInt();

                            computadora = imp.buscar(indice);
                            System.out.println("Se encontro" + computadora);

                        } catch (Exception e) {
                            System.out.println("No existe ese registro");
                        }

                    } else
                        System.out.println("no existe ese registro");
                    break;
                }
                case 4: {
                    if (imp.mostrar().size() > 0) {
                        try {
                            System.out.println("Ingrese el indice del registro a editar");
                            lectura = new Scanner(System.in);
                            indice = lectura.nextInt();

                            computadora = imp.buscar(indice);
                            System.out.println("Se encontro" + computadora.getMarca());

                            System.out.println("Ingrese el nuevo precio");
                            lectura = new Scanner(System.in);
                            precio = lectura.nextFloat();
                            computadora.setPrecio(precio);
                            imp.editar(indice, computadora);
                            System.out.println("se edito");

                        } catch (Exception e) {
                            System.out.println("No existe ese registro");

                        }

                    } else
                        System.out.println("No hay registros");
                    break;
                }
                case 5: {
                    if (imp.mostrar().size() > 0)
                        try {
                            System.out.println("Ingrese el indice del registro a eliminar");
                            lectura = new Scanner(System.in);
                            indice = lectura.nextInt();
                            imp.eliminar(indice);
                            System.out.println("Se elimino");

                        } catch (Exception e) {
                            System.out.println("No existe ese registro");
                        }
                    else
                        System.out.println("No hay registros");
                    break;
                }
                case 6: { // BUSCAR POR MARCA
                    if (imp.mostrar().isEmpty())
                        System.out.println("No hay registros");
                    else {
                        System.out.println("Ingrese la marca");
                        lectura = new Scanner(System.in);
                        marca = lectura.nextLine();
                        computadora = imp.buscarXmar(marca);

                        if (computadora != null)
                            System.out.println(computadora);
                        else
                            System.out.println("No existe ese registro");
                    }
                    break;
                }
                case 7: { // BUSCAR POR SO
                    System.out.println("Ingrese el sistema operativo a buscar:");
                    lectura = new Scanner(System.in);
                    so = lectura.nextLine();

                    if (imp.buscarXso(so).size() > 0)
                        System.out.println(imp.buscarXso(so));
                    else {
                        System.out.println("No se encontraron computadoras con ese sistema operativo");
                    }
                    break;
                }
                case 8: { // EDITAR STOCK BUSCANDO POR MARCA
                    System.out.println("Ingrese la marca a actualizar:");
                    lectura = new Scanner(System.in);
                    marca = lectura.nextLine();

                    computadora = imp.buscarXmar(marca);

                    if (computadora != null) {
                        System.out.println("Ingrese el nuevo stock");
                        lectura = new Scanner(System.in);
                        stock = lectura.nextInt();
                        computadora.setStock(stock);
                        // Si hay un método en Implementacion para guardar el cambio, llamarlo aquí
                        imp.editar(imp.mostrar().indexOf(computadora), computadora);
                    } else
                        System.out.println("no existe esa marca para editar");
                    break;
                }
                case 9: { // ELIMINAR BUSCANDO POR MARCA
                    System.out.println("Ingrese la marca del registro para eliminar");
                    lectura = new Scanner(System.in);
                    marca = lectura.nextLine();
                    imp.eliminarXmar(marca);
                    break;
                }
                case 10: {
                    System.out.println("Saliendo...");
                    break;
                }
                default: {
                    System.out.println("Opcion no valida");
                    break;
                }
            }

        } while (menuPrinc != 10);
    }
}