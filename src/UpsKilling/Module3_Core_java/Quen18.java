package UpsKilling.Module3_Core_java;

public class Quen18 {
    public static void main(String[] args) {
        Animal animal = new Animal();
        Dog dog = new Dog();

        animal.makeSound();   // Animal makes a sound
        dog.makeSound();
    }

}
class Animal {

    public void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {


    public void makeSound() {
        System.out.println("Bark");
    }
}
