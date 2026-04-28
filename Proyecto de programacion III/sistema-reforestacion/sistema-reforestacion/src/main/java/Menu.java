/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author renmo
 */
package com.reforestacion.sistema.vista;

import com.reforestacion.sistema.model.Arbol;
import com.reforestacion.sistema.service.ArbolService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

//@Component
public class Menu implements CommandLineRunner {

    private final ArbolService service;

    public Menu(ArbolService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== SISTEMA REFORESTACIÓN ===");
            System.out.println("1. Registrar");
            System.out.println("2. Listar");
            System.out.println("3. Eliminar");
            System.out.println("4. Actualizar");
            System.out.println("5. Reportes");
            System.out.println("0. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    if (nombre.isEmpty()) {
                        System.out.println("Campo vacío");
                        break;
                    }

                    System.out.print("Tipo árbol: ");
                    String tipo = sc.nextLine();

                    System.out.print("Ubicación: ");
                    String ubicacion = sc.nextLine();

                    System.out.print("Cantidad: ");
                    int cantidad = sc.nextInt();

                    if (cantidad < 0) {
                        System.out.println("Cantidad inválida");
                        break;
                    }

                    service.guardar(new Arbol(nombre, tipo, ubicacion, cantidad));
                    break;

                case 2:for (Arbol a : service.listar()) {

    System.out.println("\nID: " + a.getId());
    System.out.println("Nombre: " + a.getNombreVoluntario());
    System.out.println("Tipo árbol: " + a.getTipoArbol());
    System.out.println("Ubicación: " + a.getUbicacion());
    System.out.println("Cantidad: " + a.getCantidad());
    System.out.println("------------------------");
}
                    break;

                case 3:
                    System.out.print("ID a eliminar: ");
                    service.eliminar(sc.nextLong());
                    break;

                case 4:
                    System.out.print("ID: ");
                    Long id = sc.nextLong();
                    sc.nextLine();

                    System.out.print("Nuevo nombre: ");
                    String n = sc.nextLine();

                    System.out.print("Nuevo tipo: ");
                    String t = sc.nextLine();

                    System.out.print("Nueva ubicación: ");
                    String u = sc.nextLine();

                    System.out.print("Nueva cantidad: ");
                    int c = sc.nextInt();

                    service.actualizar(id, new Arbol(n, t, u, c));
                    break;

               case 5:
    System.out.println("\n=== REPORTES ===");

    int total = service.total();
    double promedio = service.promedio();
    Arbol mayor = service.mayor();

    System.out.println("Total de árboles plantados: " + total);
    System.out.println("Promedio por registro: " + promedio);

    if (mayor != null) {
        System.out.println("Voluntario con más árboles: " 
            + mayor.getNombreVoluntario() 
            + " (" + mayor.getCantidad() + ")");
    }

    break;
            }

        } while (opcion != 0);
    }
}