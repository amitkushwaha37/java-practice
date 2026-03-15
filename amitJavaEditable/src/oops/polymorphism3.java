
package oops;

class Example3 {
    
    // Static variable (Class level)
    static int staticVar = 100;
    
    // Non-static variable (Instance level)
    int instanceVar = 200;
    
    static void m1() {  // Method Hiding (Compile time resolution)
        System.out.println("Example3 m1");
    }
    
    void m2() { // Method Overriding (Run time resolution)
        System.out.println("Example3 m2");
    }
    
    void m3() {
        System.out.println("Example3 m3");
    }
    
    void m4() {
        System.out.println("Example3 m4");
    }
}

class Sample3 extends Example3 {
    
    // Static variable in child class
    static int staticVar = 300; 
    
    // Non-static variable in child class
    int instanceVar = 400;

    static void m1() {  // Method Hiding (Compile time resolution)
        System.out.println("Sample3 m1");
    }
    
    void m2() { // Method Overriding (Run time resolution)
        System.out.println("Sample3 m2");
    }
    
    void m4(String s) { // Method Overloading (Compile time resolution)
        System.out.println("Sample3 m4(String-param): " + s);
    }
}

public class polymorphism3 {
    public static void main(String[] args) {
        
        System.out.println("===== Using Sample3 class reference =====");
        Sample3 s = new Sample3();
        s.m1();  // Calls Sample3's m1() -> Method Hiding
        s.m2();  // Calls Sample3's m2() -> Method Overriding
        s.m3();  // Calls Example3's m3() (not overridden)
        s.m4();  // Calls Example3's m4()
        s.m4("hk"); // Calls Sample3's overloaded m4(String)
        
        // Accessing static and non-static variables
        System.out.println("Static var (Sample3): " + Sample3.staticVar);
        System.out.println("Instance var (Sample3): " + s.instanceVar);
        
        System.out.println("===== Using Example3 class reference =====");
        Example3 e = new Example3();
        e.m1();  // Calls Example3's m1()
        e.m2();  // Calls Example3's m2()
        e.m3();  // Calls Example3's m3()
        e.m4();  // Calls Example3's m4()
        // e.m4("hk");  // Not allowed, as Example3 class has no such method
        
        // Accessing static and non-static variables
        System.out.println("Static var (Example3): " + Example3.staticVar);
        System.out.println("Instance var (Example3): " + e.instanceVar);
        
        System.out.println("===== Using Parent class reference with Child class object =====");
        Example3 e1 = new Sample3();
        e1.m1();  // Calls Example3's m1() (Method Hiding - resolved at compile time)
        e1.m2();  // Calls Sample3's m2() (Method Overriding - resolved at runtime)
        e1.m3();  // Calls Example3's m3() (Not overridden)
        e1.m4();  // Calls Example3's m4() (Not overridden)
        // e1.m4("hk");  // Not allowed as reference is of Example3 class
        
        // Accessing static and non-static variables
        System.out.println("Static var (Parent reference, Example3.staticVar): " + Example3.staticVar);
        System.out.println("Static var (Parent reference, Sample3.staticVar): " + Sample3.staticVar);
        System.out.println("Instance var (Parent reference, e1.instanceVar): " + e1.instanceVar);
    }
}
