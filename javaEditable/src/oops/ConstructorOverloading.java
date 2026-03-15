package oops;


class Vehicle{
	int id;
	String category;
	String name;
	String nickname;
	
	Vehicle(){
		this(1000);
	}

	public Vehicle(int i) {
		this(i,"Cat");
		System.out.println(" print id:-"+ i);
	}

	public Vehicle(int i, String category) {
		this(i,category,"meow");
		System.out.println("Category of animal:-"+ category);
	}
	Vehicle(int i, String category, String name){
		this(i , category, name, "pewpew");
		System.out.println("name of animal:-"+name);
	}

	public Vehicle(int i, String category2, String name, String nickname) {
		this.id = i;
		this.category = category2;
		this.name = name;
		this.nickname = nickname;
	}
	
	@Override
	public String toString() {
		
		return id + " " + name +" " + category+ " " + nickname;

	}
}
public class ConstructorOverloading {
	public static void main(String[] args) {
		Vehicle a = new Vehicle();
		System.out.println(a.toString());
	}
}
