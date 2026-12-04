package task2;


public class Task2 {

  public static void main(String[] args) {
    // Create an array of Vehicles making use of the Vehicle class and its subclasses
    Vehicle[] vehicles = new Vehicle[3];
    vehicles[0] = new Car("Toyota", "Camry", 2015, 4);
    vehicles[1] = new Motorcycle("Harley-Davidson", "Street 750", 2018, true);
    vehicles[2] = new Truck("Ford", "F-150", 2020, 1.5);

    System.out.println("\nPrinting Vehicle Details:");
    System.out.println("----------------------------- \n");
    // Use polymorphism to call methods on all vehicles in the array
    for (Vehicle vehicle : vehicles) {
      vehicle.displayInfo();
      System.out.print("Maintenance Cost: $" + vehicle.calculateMaintenanceCost());
      // Demonstrates the use to access the subclass-specific methods using instanceof and casting
      if (vehicle instanceof Car) {
        Car car = (Car) vehicle;
        System.out.print("\nThe Car has " + + car.getNumberOfDoors() +  " doors \n\n");
      } else if (vehicle instanceof Motorcycle) {
        Motorcycle motorcycle = (Motorcycle) vehicle;
        System.out.print("\nThe motorcycle does " + (motorcycle.hasSidecar() ? "" : " not ") +  "have a Sidecar \n\n");
      } else if (vehicle instanceof Truck) {
        Truck truck = (Truck) vehicle;
        System.out.print("\nThe truck can carry up to " + truck.getCargoCapacity() + " tons \n\n"); 
      }
    }
  }
  
}
