/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import dao.ProductoDAO;
import modelo.Producto;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ProductoDAO dao = new ProductoDAO();
        Scanner sc = new Scanner(System.in);

        int opcion;

        do {

            System.out.println("\n===== TIENDA ORM =====");
            System.out.println("1. Insertar producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Actualizar producto");
            System.out.println("4. Eliminar producto");
            System.out.println("5. Salir");
            System.out.print("Opcion: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.next();

                    System.out.print("Categoria: ");
                    String categoria = sc.next();

                    dao.insertar(new Producto(nombre, categoria));
                    System.out.println("Producto guardado.");
                    break;

                case 2:
                    System.out.println("LISTA DE PRODUCTOS:");
                    dao.listar().forEach(p ->
                        System.out.println(p.getId() + " | " + p.getNombre() + " | " + p.getCategoria())
                    );
                    break;

                case 3:
                    System.out.print("ID: ");
                    int idU = sc.nextInt();
                    
                    System.out.print("Opcion: ");
                    opcion = sc.nextInt();
                    
                    sc.nextLine();
                    
                    System.out.print("Nombre: ");
                    String n = sc.nextLine();

                    System.out.print("Categoria: ");
                    String c = sc.nextLine();

                    Producto p = new Producto(n, c);
                    p.setId(idU);
                    dao.actualizar(p);
                    System.out.println("Actualizado.");
                    break;

                case 4:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    dao.eliminar(id);
                    System.out.println("Eliminado.");
                    break;
            }

        } while (opcion != 5);

        System.out.println("Saliendo...");
    }
}