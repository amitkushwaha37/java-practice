package JavaRevision;

public class P06_constructorOverloading {

    String name;
    String country;
    int age;
    int year;
    
    // Constructor with four parameters
    P06_constructorOverloading(String name, String country, int age, int year){
        this.name = name;
        this.country = country;
        this.age = age;
        this.year = year;
    }
    
    // Constructor with three parameters (chaining to the four-parameter constructor)
    P06_constructorOverloading(String country, int age, int year){
        this("Unknown", country, age, year); // chaining to the four-parameter constructor
    }
    
    // Constructor with two parameters (chaining to the three-parameter constructor)
    P06_constructorOverloading(int age, int year){
        this("Unknown", age, year); // chaining to the three-parameter constructor
    }
    
    // Constructor with one parameter (chaining to the two-parameter constructor)
    P06_constructorOverloading(int year){
        this(0, year); // chaining to the two-parameter constructor
    }
    
    public static void main(String[] args) {
        // Creating objects using different constructors
        P06_constructorOverloading ref1 = new P06_constructorOverloading("Sumit", "India", 23, 2024);
        P06_constructorOverloading ref2 = new P06_constructorOverloading("India", 23, 2024);
        P06_constructorOverloading ref3 = new P06_constructorOverloading(23, 2024);
        P06_constructorOverloading ref4 = new P06_constructorOverloading(2024);
        
        // Printing values of fields for each object
        System.out.println("Object ref1:");
        System.out.println("Name: " + ref1.name);
        System.out.println("Country: " + ref1.country);
        System.out.println("Age: " + ref1.age);
        System.out.println("Year: " + ref1.year);
        
        System.out.println("\nObject ref2:");
        System.out.println("Name: " + ref2.name);
        System.out.println("Country: " + ref2.country);
        System.out.println("Age: " + ref2.age);
        System.out.println("Year: " + ref2.year);
        
        System.out.println("\nObject ref3:");
        System.out.println("Name: " + ref3.name);
        System.out.println("Country: " + ref3.country);
        System.out.println("Age: " + ref3.age);
        System.out.println("Year: " + ref3.year);
        
        System.out.println("\nObject ref4:");
        System.out.println("Name: " + ref4.name);
        System.out.println("Country: " + ref4.country);
        System.out.println("Age: " + ref4.age);
        System.out.println("Year: " + ref4.year);
    }
}
