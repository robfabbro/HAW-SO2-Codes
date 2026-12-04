package task3;

public class Task3 {

  public static void main(String[] args) {
    // creates our 3 animals
    Bird bird = new Bird("Tweety", "Canary", 2);
    Duck duck = new Duck("Donald", "Mallard", 3);
    Dog dog = new Dog("Buddy", "Golden Retriever", 5);

    // calling bird methods
    bird.displayInfo();
    bird.makeSound();
    bird.fly();

    System.out.println();

    // calling duck methods
    duck.displayInfo();
    duck.makeSound();
    duck.swim();
    duck.fly();

    System.out.println();

    // calling dog methods
    dog.displayInfo();
    dog.makeSound();

    // Demonstrates interface polymorphism with flyable and bird
    Flyable flyableBird = bird;
    flyableBird.fly();  

    // Demonstrates interface polymorphism with swimmable and duck
    Swimmable swimmableDuck = duck;
    swimmableDuck.swim();
  }
  
}
