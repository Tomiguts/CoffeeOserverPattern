/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package CoffeeShop;

import CoffeeTasters.Observer;

/**
 *
 * @author Patro
 */
public interface Admin {
    
    public void registerBarista(Observer observer);
    public void removeBarista(Observer observer);
    public void notifyBarista();
    
}
