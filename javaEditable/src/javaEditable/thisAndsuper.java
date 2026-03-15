package javaEditable;

class Animal{
	private int id;
	private int roll;
	private String name;
	
	
	Animal(int id,int roll){
		this.id = id;
		this.roll = roll;
	}
	//this() calling Statement(calling super constructor
	Animal(String name){
		this(id, roll);
		this.name = name;
		
	}
	
	public int getId() {
		return id;
	}
	public int getRoll() {
		return roll;
	}

	public String getName() {
		return name;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}
	public void setName(String name) {
		this.name = name;
	}
}
public class thisAndsuper {

	public static void main(String[] args) {
		
	}

}
