package oops;

class Bicycle {
	 // the Bicycle class has two fields
	 public int gear;
	 public int speed;
	 
	public Bicycle(int gear, int speed) {
		this.gear = gear;
		this.speed = speed;
	}
	public void applyBrake(int decrement) {
		
		speed=speed-decrement;
	}
	public void speedGear(int increment) {
		speed=speed + increment;
	}
	@Override
	public String toString() {
		return "Bicycle [gear=" + gear + ", speed=" + speed + "]";
	}
	
}


class MotorBike extends Bicycle{
	
	public int seatHeight;

	public MotorBike(int gear, int speed, int seathead) {
		super(gear, speed);
		seatHeight=seathead;
	}
	
	public void setseatHeight(int newValue) {
		seatHeight=newValue;
	}

	@Override
	public String toString() {
		return "MotorBike ["+ super.toString() +"seatHeight=" + seatHeight + "]";
	}
	
}


public class Inheritance {

	public static void main(String[] args) {
		
		MotorBike bike = new MotorBike(12, 9, 67);
		System.out.println(bike);
		System.out.println("--------");
		bike.speedGear(400);
		bike.applyBrake(4);
		bike.setseatHeight(9);
		
		System.out.println(bike.toString());

	}

}
