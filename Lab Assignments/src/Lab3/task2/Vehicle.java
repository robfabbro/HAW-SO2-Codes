package task2;
/*
Create a vehicle management system that demonstrates inheritance and polymorphism. This task will 
help you understand method overriding and polymorphic behavior.
Create a class hierarchy for different types of vehicles:
• Base class Vehicle with common properties (brand, model, year)
• Subclasses Car, Motorcycle, and Truck that extend Vehicle
• Each subclass should have specific attributes and override methods appropriately
Your program should:
1. Create a base Vehicle class with:
• Protected attributes: brand, model, year
• Constructor and getter methods
• A displayInfo() method that shows basic vehicle information
• An abstract or overridable calculateMaintenanceCost() method
⁠2. Create subclasses that:
• Add specific attributes (e.g., numberOfDoors for Car, cargoCapacity for Truck)
• Override displayInfo() to include subclass-specific information
• Implement calculateMaintenanceCost() with different formulas
3. Create an array of Vehicle objects containing different types
⁠4. Use polymorphism to call methods on all vehicles in the array
Requirements
• Use inheritance with extends keyword
• Demonstrate method overriding with @Override annotation
• Create polymorphic behavior using Vehicle array containing different subclasses
• Use protected access modifiers appropriately
*/

public abstract class Vehicle {

  protected String brand;
  protected String model;
  protected int year;

  public Vehicle(String brand, String model, int year) {
    this.brand = brand;
    this.model = model;
    this.year = year;
  }

  public String getBrand() {
    return brand;
  }

  public String getModel() {
    return model;
  }

  public int getYear() {
    return year;
  }

  public void displayInfo() {
    System.out.println("Vehicle Info: " + brand + " " + model + " (" + year + ")");
  }

  public abstract double calculateMaintenanceCost();
  
}
