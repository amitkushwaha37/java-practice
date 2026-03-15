package oops;

// Method Overriding -- Dynamic binding / Runtime Polymorphism
class Animal {
    void announce() {
        System.out.println("Super class method");
    }

    void guardHouse() {
        System.out.println("Animal is guarding");
    }
}

class Cat extends Animal {
    @Override
    void announce() {  // Overriding method
        System.out.println("Sub class method");
    }

    void guardHome() {  // Unique method in Cat
        System.out.println("Cat is guarding");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        // Upcasting: Parent reference = Child object
        Animal animalRef = new Cat();  
        animalRef.announce();    // ✅ Calls overridden method from Cat → "Sub class method"
        animalRef.guardHouse();  // ✅ Calls inherited method from Animal → "Animal is guarding"

        // ❌ animalRef.guardHome();  // ERROR! Parent reference can't access child-specific methods

        // Downcasting: Converting Parent reference to Child reference
        Cat catRef = (Cat) animalRef;
        catRef.announce();   // ✅ Calls overridden method from Cat → "Sub class method"
        catRef.guardHome();  // ✅ Now accessible → "Cat is guarding"
        catRef.guardHouse(); // ✅ Still accessible from superclass → "Animal is guarding"
    }
}
