/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tejaresproblem1;

/**
 *
 * @author User
 */
public class Car extends Vehicle {
    private int numDoors;

    public Car(int numDoors, String brand, String model, int year) {
        super(brand, model, year, engine);
        this.numDoors = numDoors;
    }

    public int getNumDoors() {
        return numDoors;
    }

    public void setNumDoors(int numDoors) {
        this.numDoors = numDoors;
    }

    @Override
    public String toString() {
        return "Car{" + "numDoors=" + numDoors + '}';
    }

  

    

    @Override
    public void startEngine() {
    }

    @Override
    public void stopEngine() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
}
    

  