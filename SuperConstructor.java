class Animal {

    String name;

    Animal(String name) {
        this.name = name;
    }

    void displayAnimal() {
        System.out.println("Animal Name: " + name);
    }
}

class Dog extends Animal {

    String breed;

    Dog(String name, String breed) {

        // Call parent class constructor
        super(name);

        this.breed = breed;
    }

    void displayDog() {
        System.out.println("Animal Name: " + name);
        System.out.println("Breed: " + breed);
    }
}

public class SuperConstructor {
    public static void main(String[] args) {

        Dog dog = new Dog("Buddy", "Golden Retriever");

        dog.displayAnimal();
        dog.displayDog();
    }
}
