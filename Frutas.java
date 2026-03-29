/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.semana15;
import java.util.HashSet;
import java.util.Set;
/**
 * ESTUDIANTE: ERICK YAMBERLA
 * @author ASUS-PC
 */
public class Frutas {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Listado de frutas
        Set<String> productos = new HashSet<>();
        productos.add("Manzana");
        productos.add("Sandía");
        productos.add("Piña");
        productos.add("Frutilla");
        productos.add("Mora");
        productos.add("Kiwi");
        productos.add("Durazno");
        productos.add("Banano");
        // Imprimir en consola las frutas
        System.out.println("---LISTADO DE FRUTAS---");
        for (String fruta : productos) {
            System.out.println("- " + fruta);
        }
        System.out.println("-------------------------");
        // Eliminar un elemento
        productos.remove("Piña");
        System.out.println("\nAviso: Se eliminó a Piña");
        System.out.println("Total de frutas: " + productos.size());
    }
}
