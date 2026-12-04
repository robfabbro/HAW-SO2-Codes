package task2;

public class Truck extends Vehicle {

  private double cargoCapacity; // in tons

  public Truck(String brand, String model, int year, double cargoCapacity) {
    super(brand, model, year);
    this.cargoCapacity = cargoCapacity;
  }

  public double getCargoCapacity() {
    return cargoCapacity;
  }

  @Override
  public void displayInfo() {
    System.out.println("Truck Info: " + brand + " " + model + " (" + year + "), Cargo Capacity: " + cargoCapacity + " tons");
  }

  @Override
  public double calculateMaintenanceCost() {
    return (2026 - year) * 200.0; // Older trucks cost more
  }
  
}
