package JavaRevision;

class animal{
	private String breeds;
	private int age;
	
	animal(String breeds,int age){
		this.breeds = breeds;
		this.age = age;
	}
	public String getBreeds(){
		return breeds;
	}
	public  void setBreeds(String breeds){
		this.breeds = breeds;
	}
	public int getAge(){
		return age;
	}
	public  void setAge(int age){
		this.age = age;
	}
	public static void eat(){
		System.out.println("animal eats");
	}
}
class horse extends animal{
	horse(String breeds,int age){
		super(breeds, age);
	}
}
public class P04_1_singleLevel {

	public static void main(String[] args) {
		horse ref = new horse("poland",43);
		System.out.println("Original Breeds: " + ref.getBreeds()); // Printing original breeds
	    System.out.println("Original Age: " + ref.getAge()); // Printing original age
		ref.setBreeds("german");
		ref.setAge(23);
		System.out.println("Breed of animal: " + ref.getBreeds());
		System.out.println("Age of animal: " + ref.getAge());

	}

}
