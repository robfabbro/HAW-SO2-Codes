package task2;

public class Motorcycle extends Vehicle {

  private boolean hasSidecar;

  public Motorcycle(String brand, String model, int year, boolean hasSidecar) {
    super(brand, model, year);
    this.hasSidecar = hasSidecar;
  }

  public boolean hasSidecar() {
    return hasSidecar;
  }

  @Override
  public void displayInfo() {
    System.out.println("Motorcycle Info: " + brand + " " + model + " (" + year + "), Sidecar: " + (hasSidecar ? "Yes" : "No"));
  }

  @Override
  public double calculateMaintenanceCost() {
    return (2026 - year) * 100.0; // Older motorcycles cost more
  }
  
}
