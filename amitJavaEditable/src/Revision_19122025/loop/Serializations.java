package Revision_19122025.loop;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

//Serialization

class Engine {
    int power = 100;
}

class Store implements Serializable{	
	
	private static final long serialVersionUID = 1L;
	
	int storeId;
	String storeName;
	 transient Engine engine;
	
	Store(int storeId, String storeName,Engine engine){
		this.storeId=storeId;
		this.storeName= storeName;
		this.engine=engine;
	}
}

public class Serializations {

	public static void main(String[] args) throws Exception {
//		Store store = new Store(1, "Gucci", new Engine());
//		
//		FileOutputStream fs= new FileOutputStream("Engine.txt");
//		ObjectOutputStream os = new ObjectOutputStream(fs);
//		os.writeObject(store);
		
		FileInputStream fs = new FileInputStream("Engine.txt");
		ObjectInputStream os = new ObjectInputStream(fs);
		
		Store store = (Store) os.readObject();
		
		System.out.println(store.storeId + " = "+ store.storeName);
		
		System.out.println(store.engine);
		
		os.close();
		fs.close();
		 System.out.println("Object serialized successfully");
		
	}
	
}
