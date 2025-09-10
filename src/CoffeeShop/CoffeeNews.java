/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package CoffeeShop;

import CoffeeTasters.CoffeeBarista;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import CoffeeShop.CoffeeInfo;
import CoffeeTasters.Observer;

/**
 *
 * @author Patro
 */
public class CoffeeNews {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("=== SISTEMA DE GESTIÓN DE PEDIDOS DE CAFÉ ===\n");
    
    // Crear el Subject (CoffeeInfo)
    CoffeeInfo coffeeInfo = new CoffeeInfo();
    
    // Crear baristas iniciales - se auto-registran en el constructor
    CoffeeBarista barista1 = new CoffeeBarista(coffeeInfo);
    CoffeeBarista barista2 = new CoffeeBarista(coffeeInfo);
    
    System.out.println("--- BARISTAS REGISTRADOS INICIALMENTE ---");
    System.out.println("- Barista 1");
    System.out.println("- Barista 2");
    
    boolean continuar = true;
    int contadorBaristas = 3; // Para nombres únicos
    
    while (continuar) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("MENÚ DE OPCIONES:");
        System.out.println("1. Ver datos actuales del pedido");
        System.out.println("2. Agregar nuevo pedido");
        System.out.println("3. Crear nuevo barista");
        System.out.println("4. Eliminar barista");
        System.out.println("5. Ver baristas registrados");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción: ");
        
        int opcion = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer
        
        switch (opcion) {
            case 1:
                System.out.println("\n--- DATOS ACTUALES DEL PEDIDO ---");
                if (coffeeInfo.getName() == null || coffeeInfo.getName().isEmpty()) {
                    System.out.println("No hay pedidos registrados aún.");
                    System.out.println("Use la opción 2 para agregar un nuevo pedido.");
                } else {
                    System.out.println("Nombre del cafe: " + coffeeInfo.getName());
                    System.out.println("Altura: " + coffeeInfo.getCoffeeHeight() + " metros");
                    System.out.println("Varietal: " + coffeeInfo.getVarietal());
                    System.out.println("Notas: " + coffeeInfo.getNotes());
                    System.out.println("Origen: " + coffeeInfo.getCoffeeOrigin());
                }
                break;
                
            case 2:
                System.out.println("\n--- AGREGAR NUEVO PEDIDO ---");
                System.out.print("Nombre del cliente: ");
                String nombre = scanner.nextLine();
                
                System.out.print("Altura de cultivo (msnm): ");
                String altura = scanner.nextLine();
                
                System.out.print("Varietal del café: ");
                String varietal = scanner.nextLine();
                
                System.out.print("Notas de cata: ");
                String notas = scanner.nextLine();
                
                System.out.print("Origen del café: ");
                String origen = scanner.nextLine();
                
                coffeeInfo.setNews(nombre, altura, varietal, notas, origen);
                break;
                
            case 3:
                System.out.println("\n--- CREAR NUEVO BARISTA ---");
                CoffeeBarista nuevoBarista = new CoffeeBarista(coffeeInfo);
                System.out.println("¡Barista " + contadorBaristas + " creado y registrado exitosamente!");
                contadorBaristas++;
                break;
                
            case 4:
                System.out.println("\n--- ELIMINAR BARISTA ---");
                if (coffeeInfo.getObserverCount() == 0) {
                    System.out.println("No hay baristas para eliminar.");
                    break;
                }
                
                List<Observer> observersList = coffeeInfo.getObservers();
                System.out.println("Baristas disponibles:");
                for (int i = 0; i < observersList.size(); i++) {
                    System.out.println((i + 1) + ". Barista " + (i + 1));
                }
                
                System.out.print("Seleccione el número del barista a eliminar: ");
                int indiceEliminar = scanner.nextInt() - 1;
                scanner.nextLine(); // Limpiar buffer
                
                if (indiceEliminar >= 0 && indiceEliminar < observersList.size()) {
                    Observer baristaAEliminar = observersList.get(indiceEliminar);
                    coffeeInfo.removeBarista(baristaAEliminar);
                    System.out.println("¡Barista eliminado exitosamente!");
                } else {
                    System.out.println("Selección inválida.");
                }
                break;
                
            case 5:
                System.out.println("\n--- BARISTAS REGISTRADOS ---");
                System.out.println("Total de baristas activos: " + coffeeInfo.getObserverCount());
                if (coffeeInfo.getObserverCount() == 0) {
                    System.out.println("No hay baristas registrados actualmente.");
                } else {
                    for (int i = 0; i < coffeeInfo.getObserverCount(); i++) {
                        System.out.println("- Barista " + (i + 1));
                    }
                }
                break;
                
            case 6:
                continuar = false;
                System.out.println("\n¡Gracias por usar el Sistema de Gestión de Pedidos de Café!");
                break;
                
            default:
                System.out.println("Opción no válida. Por favor, intente nuevamente.");
        }
    }
    
    scanner.close();
    
    // Demostración adicional con datos de ejemplo si hay baristas registrados
    if (coffeeInfo.getObserverCount() > 0) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("DEMOSTRACIÓN FINAL CON DATOS DE EJEMPLO:");
        
        System.out.println("\n--- Pedido 1 ---");
        coffeeInfo.setNews("Ana Torres", "1600", "Bourbon", 
                          "Notas florales y cítricas", "Huila, Colombia");
        
        System.out.println("\n--- Pedido 2 ---");
        coffeeInfo.setNews("Pedro Silva", "1200", "Caturra", 
                          "Chocolate y nueces", "Nariño, Colombia");
        
        System.out.println("\n--- Pedido 3 ---");
        coffeeInfo.setNews("Laura Mendoza", "1800", "Gesha", 
                          "Floral y té verde", "Valle del Cauca, Colombia");
    }
    
    System.out.println("\n=== FIN DEL SISTEMA ===");
    System.out.println("Total final de baristas: " + coffeeInfo.getObserverCount());
}
    
}
