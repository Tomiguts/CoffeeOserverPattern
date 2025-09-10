/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CoffeeTasters;

import CoffeeShop.CoffeeInfo;

/**
 *
 * @author Patro
 */
public class CoffeeBarista implements Observer, Display{
    
    private String lastName = "";
    private String lastVarietal= "";
    private String lastNotes = "";
    private String lastCoffeeOrigin = "";
    private String lastCoffeeHeight = "";
    private String currentName = "";
    private String currentVarietal= "";
    private String currentNotes = "";
    private String currentCoffeeOrigin = "";
    private String currentCoffeeHeight = "";
    
    private CoffeeInfo coffeeInfo;

    public CoffeeBarista(CoffeeInfo coffeeInfo){
        this.coffeeInfo = coffeeInfo;
        coffeeInfo.registerBarista(this);
    }
    
    @Override
    public void update() {
        lastName = currentName;
        lastVarietal = currentVarietal;
        lastNotes = currentNotes;
        lastCoffeeOrigin = currentCoffeeOrigin;
        lastCoffeeHeight = currentCoffeeHeight;
        String[] news = coffeeInfo.getNews();
        currentName = news[0];
        currentCoffeeHeight = news[1];
        currentVarietal = news[2];
        currentNotes = news[3];
        currentCoffeeOrigin = news[4];
        display();
    }
    @Override
    public void display() {
    System.out.println("\n[Coffee Order Display]");
    System.out.println("Nombre actual: " + currentName);
    
    if (lastName == null || lastName.isEmpty()) {
        System.out.println("Estado: Procesando primer pedido...");
        return;
    }
    
    // Comparar cambios en el pedido
    String orderStatus = "";
    if (!currentName.equals(lastName)) {
        orderStatus = "Nuevo cliente detectado";
    } else if (!currentVarietal.equals(lastVarietal)) {
        orderStatus = "Cambio en variedad de café";
    } else if (!currentNotes.equals(lastNotes)) {
        orderStatus = "Modificación en notas del pedido";
    } else if (!currentCoffeeOrigin.equals(lastCoffeeOrigin)) {
        orderStatus = "Cambio de origen del café";
    } else if (!currentCoffeeHeight.equals(lastCoffeeHeight)) {
        orderStatus = "Ajuste en altura de cultivo";
    } else {
        orderStatus = "Pedido sin cambios";
    }
    
    System.out.println("Estado del pedido: " + orderStatus);
    System.out.println("Altura de cultivo: " + currentCoffeeHeight + " msnm");
    System.out.println("Varietal: " + currentVarietal);
    System.out.println("Notas de cata: " + currentNotes);
    System.out.println("Origen: " + currentCoffeeOrigin);
    
    // Información adicional basada en la altura de cultivo
    try {
        int height = Integer.parseInt(currentCoffeeHeight);
        if (height > 1500) {
            System.out.println("Calidad: Café de altura premium - Acidez y complejidad alta");
        } else if (height < 800) {
            System.out.println("Calidad: Café de baja altura - Cuerpo robusto");
        } else {
            System.out.println("Calidad: Café de altura media - Balance equilibrado");
        }
    } catch (NumberFormatException e) {
        System.out.println("Calidad: Información de altura no disponible");
    }
}
}
