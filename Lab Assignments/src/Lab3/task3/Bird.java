package task3;

public class Bird extends Animal implements Flyable {
    public Bird(String name, String species, int age) {
        super(name, species, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Chirp chirp!");
    }

    @Override
    public void fly() {
        System.out.println(name + " is flying.");
    } 
}
