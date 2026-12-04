package task2;

public class Car extends Vehicle {

  private int numberOfDoors;

  public Car(String brand, String model, int year, int numberOfDoors) {
    super(brand, model, year);
    this.numberOfDoors = numberOfDoors;
  }

  public int getNumberOfDoors() {
    return numberOfDoors;
  }

  @Override
  public void displayInfo() {
    System.out.println("Car Info: " + brand + " " + model + " (" + year + "), Doors: " + numberOfDoors);
  }

  @Override
  public double calculateMaintenanceCost() {
    return (2026 - year) * 150.0; // Older cars cost more
  }

}
