package javaEditable;

class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Cat extends Animal {
    void meow() {
        System.out.println("Cat is meowing");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

public class TypeCasting {
    public static void main(String[] args) {
        // Upcasting: Storing child objects (Cat & Dog) in Animal reference
        Animal myCat = new Cat();
        Animal myDog = new Dog();

        myCat.eat();  // Calls Animal's eat() method
        myDog.eat();  // Calls Animal's eat() method

        // Downcasting: Converting Animal reference back to its original type
        if (myCat instanceof Cat) {
            Cat myActualCat = (Cat) myCat;
            myActualCat.meow(); // Calls Cat's meow() method
        }

        if (myDog instanceof Dog) {
            Dog myActualDog = (Dog) myDog;
            myActualDog.bark(); // Calls Dog's bark() method
        }
    }
}
