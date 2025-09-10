/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CoffeeShop;

import CoffeeTasters.Observer;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Patro
 */
public class CoffeeInfo implements Admin{
    private List<Observer> observers;
    private String varietal;
    private String notes;
    private String coffeeOrigin;
    private String coffeeHeight;
    private String name;
    
    public CoffeeInfo(){
        observers = new ArrayList<>();
    };
    
    public int getObserverCount() {
    return observers.size();
    }
    
    @Override
    public void registerBarista(Observer observer) {
        observers.add(observer);
        System.out.println("Barista regitrado. Total:" + observers.size());
    }

    @Override
    public void removeBarista(Observer observer) {
        observers.remove(observer);
        System.out.println("Barista eliminado. Total:" + observers.size());
    }

    @Override
    public void notifyBarista() {
        for (Observer observer : observers){
            observer.update();
        }
    }
    
    public List<Observer> getObservers() {
    return new ArrayList<>(observers); 
    }
    
    public String[] getNews(){
        return new String[]{name,coffeeHeight,varietal, notes, coffeeOrigin};
    }
    
    public void setNews(String name,String coffeeHeight,String varietal, String notes, String coffeeOrigin){
        this.name = name;
        this.coffeeHeight = coffeeHeight;
        this.varietal = varietal;
        this.notes = notes;
        this.coffeeOrigin = coffeeOrigin;
        
        System.out.println("\n=== NUEVO ENVIO DE CAFE ===");
        System.out.println("Nombre: " + name);
        System.out.println("Altura: " + coffeeHeight + "m");
        System.out.println("varietal: " + varietal);
        System.out.println("Notas: " + notes);
        System.out.println("Origen: " + coffeeOrigin);
        System.out.println("===================================");
        
        notifyBarista();
    }
    
    public String getName(){
        return name;
    }
    
    public String getCoffeeHeight(){
        return coffeeHeight;
    }
    
    public String getVarietal(){
        return varietal;
    }
    
    public String getNotes(){
        return notes;
    }
    
    public String getCoffeeOrigin(){
        return coffeeOrigin;
    }
    
    
}
