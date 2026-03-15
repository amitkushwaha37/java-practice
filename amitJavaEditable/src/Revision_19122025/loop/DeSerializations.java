package Revision_19122025.loop;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

class Store implements Serializable{
	
	private static final long serialVersionUID =1L;
	
	int storeId;
	String storeName;
	String storeLoc;
	
	public Store(int storeId, String storeName,String storeLoc) {
		this.storeId = storeId;
		this.storeName = storeName;
		this.storeLoc=storeLoc;
	}
	
	
}



public class DeSerializations  {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		
		FileInputStream fi = new FileInputStream("amit.txt");
		ObjectInputStream os = new ObjectInputStream(fi);
		
		Store store = (Store) os.readObject();
		
		System.out.println(store.storeId + " = "+ store.storeName);
		os.close();
		fi.close();
	}

}
