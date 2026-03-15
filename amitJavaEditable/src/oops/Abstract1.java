package oops;


abstract class Vehicle{
	String brand;
	int speed;
	
	static {
		System.out.println("static block = loading vehicle class");
	}
	
	{
		System.out.println("instance block : initializer vehicle....");
	}

//constructor
	Vehicle(String brand, int speed){
		this.brand = brand;
		this.speed = speed;
		System.out.println("Constructor: Vehicle " + brand + "created with speed" + speed + "km/h.");
	}
	
	abstract void start();
	
	void stop() {
		System.out.println(brand + "is stopping.");
	}
	
}

abstract class Car extends Vehicle {
	
	int fuelCapacity;
	
	static {
		System.out.println("static block: Loading car class..");
	}
	
	{
		System.out.println("Instance block : preapering Car");
	}
	 
	Car(String brand, int speed, int fuelCapacity){
		super(brand,speed);
		this.fuelCapacity= fuelCapacity;
		System.out.println("Constructor : car with fuel capacity"+ fuelCapacity + "L.");
	}
	
	abstract void drive();
}


class ElectricCar extends Car{
	
	int batteryLife;
	
	static {
		System.out.println("static block: Loading Electriccar class..");
	}
	
	{
		System.out.println("Instance block : preapering ElectricCar");
	}
	
	 ElectricCar(String brand, int speed, int fuelCapacity,int batteryLife){
		super(brand,speed,fuelCapacity);
		this.batteryLife= batteryLife;
		System.out.println("Constructor : Electriccar with Battery Life of"+ batteryLife + "hour.");
	}

	@Override
	void drive() {
		System.out.println(brand + "(Electric Car is starting silently at speed of ) " + speed+ "km/hr");
		
	}

	@Override
	void start() {
		System.out.println(brand + " is driving using battery powder. ");
		
	}
	 	 
}

public class Abstract1 {

	public static void main(String[] args) {
		System.out.println("creating electric car object..");
		ElectricCar myCar = new ElectricCar("volvo", 200, 50, 90);
				myCar.start();
		        myCar.drive();
		        myCar.stop();
	
		        System.out.println("==========================");
		        
	Vehicle v = new ElectricCar("ford", 100, 100, 100);
	v.start();
	v.stop();
	
	System.out.println("=============================");
				
	Car C = new ElectricCar("Mustang", 400, 300, 300);
	C.start();
	C.stop();
	}
	
				
	}


