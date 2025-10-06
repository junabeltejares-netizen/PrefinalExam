/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tejaresproblem1;

/**
 *
 * @author User
 */
public class Main {
    public static void main(String[] args) {
        
        Engine myEngine = new Engine(200, "Gasoline");
        Car myCar = new Car (4, "Toyota", "Camry", 2023 myEngine);
        
        System.out.println(myCar.toString());
        
    }
    
}
