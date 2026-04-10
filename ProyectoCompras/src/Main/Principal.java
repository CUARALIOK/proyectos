package Main;

import java.util.Scanner;
import Dominio.Provedores;
import LogicaMetodos.Implementacion;

public class Principal {

    public static void main(String[] args) {

        Scanner lectura = null;
        Implementacion imp = new Implementacion();

        String nombre;
        int numCel;
        String direccion;
        int opcion;

        do {
            System.out.println("\n--- MENU PROVEEDORES ---");
            System.out.println("1. Agregar proveedor");
            System.out.println("2. Buscar proveedor");
            System.out.println("3. Editar proveedor");
            System.out.println("4. Eliminar proveedor");
            System.out.println("5. Mostrar proveedores");
            System.out.println("6. Salir");

            try {
                lectura = new Scanner(System.in);
                opcion = lectura.nextInt();

                switch (opcion) {

                    case 1:
                        try {
                            System.out.println("Ingrese nombre:");
                            lectura = new Scanner(System.in);
                            nombre = lectura.nextLine();

                            System.out.println("Ingrese número de celular:");
                            lectura = new Scanner(System.in);
                            numCel = lectura.nextInt();

                            System.out.println("Ingrese dirección:");
                            lectura = new Scanner(System.in);
                            direccion = lectura.nextLine();

                            Provedores p = new Provedores();
                            p.setNombre(nombre);
                            p.setNumCel(numCel);
                            p.setDireccion(direccion);

                            imp.guardar(p);

                            System.out.println("Proveedor guardado correctamente");

                        } catch (Exception e) {
                            System.out.println("Error al guardar proveedor");
                        }
                        break;

                    case 2:
                        try {
                            System.out.println("Ingrese nombre a buscar:");
                            lectura = new Scanner(System.in);
                            nombre = lectura.nextLine();

                            Provedores encontrado = imp.buscar(nombre);

                            if (encontrado != null) {
                                System.out.println(encontrado);
                            } else {
                                System.out.println("Proveedor no encontrado");
                            }

                        } catch (Exception e) {
                            System.out.println("Error en búsqueda");
                        }
                        break;

                    case 3:
                        try {
                            System.out.println("Ingrese nombre del proveedor a editar:");
                            lectura = new Scanner(System.in);
                            nombre = lectura.nextLine();

                            Provedores existente = imp.buscar(nombre);

                            if (existente != null) {

                                System.out.println("Ingrese nuevo número de celular:");
                                lectura = new Scanner(System.in);
                                numCel = lectura.nextInt();

                                System.out.println("Ingrese nueva dirección:");
                                lectura = new Scanner(System.in);
                                direccion = lectura.nextLine();

                                existente.setNumCel(numCel);
                                existente.setDireccion(direccion);

                                imp.editar(existente);

                                System.out.println("Proveedor actualizado");

                            } else {
                                System.out.println("Proveedor no encontrado");
                            }

                        } catch (Exception e) {
                            System.out.println("Error al editar");
                        }
                        break;

                    case 4:
                        try {
                            System.out.println("Ingrese nombre del proveedor a eliminar:");
                            lectura = new Scanner(System.in);
                            nombre = lectura.nextLine();

                            imp.eliminar(nombre);

                            System.out.println("Proveedor eliminado (si existía)");

                        } catch (Exception e) {
                            System.out.println("Error al eliminar");
                        }
                        break;

                    case 5:
                        try {
                            imp.mostrar();
                        } catch (Exception e) {
                            System.out.println("Error al mostrar");
                        }
                        break;

                    case 6:
                        System.out.println("Saliendo del programa...");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Opción no válida");
                }

            } catch (Exception e) {
                System.out.println("Error en la entrada de datos");
            }

        } while (true);
    }
}