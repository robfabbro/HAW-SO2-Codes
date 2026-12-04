package task3;

public abstract class Animal {
    protected String name;
    protected String species;

    public Animal(String name, String species, int age) {
        this.name = name;
        this.species = species;
    }

    public abstract void makeSound();

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Species: " + species);
    }
}
