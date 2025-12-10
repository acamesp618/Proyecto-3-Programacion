/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto3;

import java.util.Scanner;

/**
 *
 * @author usuario
 */
public class Proyecto3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Loggearse
        String usuarioCorrecto = "alvaro";
        System.out.print("Introduce tu nombre de usuario: ");
        String usuario = sc.nextLine();

        // Dinero que tienes
        double banco = 50;
        
      
        if (usuario.equals(usuarioCorrecto)) {
            System.out.println("¡Bienvenido " + usuario + "!");

            double total = 0;
            int contador = 0;

            // Seleccionar productos
            while (true) {
                System.out.println("\nSelecciona la operación:");
                System.out.println("1. Kinder (1.50€)");
                System.out.println("2. Agua (0.80€)");
                System.out.println("3. Papas (1.20€)");
                System.out.println("4. Vapes (5.00€)");
                System.out.println("5. Papel de fumar (2.00€)");
                System.out.println("0. Pagar y salir");
                System.out.print("Elige una opción: ");

                int opcion = sc.nextInt();

                switch (opcion) {
                    case 1:
                        total += 1.50;
                        contador++;
                        System.out.println("Has seleccionado Kinder.");
                        break;
                    case 2:
                        total += 0.80;
                        contador++;
                        System.out.println("Has seleccionado Agua.");
                        break;
                    case 3:
                        total += 1.20;
                        contador++;
                        System.out.println("Has seleccionado Papas.");
                        break;
                    case 4:
                        total += 5.00;
                        contador++;
                        System.out.println("Has seleccionado Vapes.");
                        break;
                    case 5:
                        total += 2.00;
                        contador++;
                        System.out.println("Has seleccionado Papel de fumar.");
                        break;
                    case 0:
                        System.out.println("Has seleccionado "+ contador+ " artículos y un total de: "+ total+"€");
                        

                        // Dinero insuficiente
                        if (total > banco) {
                            System.out.println("No tienes suficiente dinero en el banco.");
                        } else {
                            banco -= total;
                            System.out.println("Pago realizado correctamente.");
                            System.out.println("Tu saldo restante es: "+ (int)banco+"€");
                        }
                        
                        System.out.println("\n--------------");
                        System.out.println("Gracias por tu compra. ¡Hasta luego!");
                        return;
                        

                    default:
                        System.out.println("\nOpción no válida.");
                        
                }
                
            }
        } else {
            System.out.println("Usuario incorrecto.");
        }
    }
}