package Revision_19122025.loop;

import java.io.*;

// Engine class (not serialized because transient)
class Engine {
    int power = 100;

    @Override
    public String toString() {
        return "Engine power = " + power;
    }
}

// Storesw1 class
class Storesw1 implements Serializable {

    private static final long serialVersionUID = 1L;

    int storeId;
    String storeName;

    // ❗ transient → will NOT be saved
    transient Engine engine;

    Storesw1(int storeId, String storeName, Engine engine) {
        this.storeId = storeId;
        this.storeName = storeName;
        this.engine = engine;
    }
}

public class Serializations {

    public static void main(String[] args) {

        // Step 1: Create object
        Storesw1 Storesw1 = new Storesw1(1, "Gucci", new Engine());

        // ================== SERIALIZATION ==================
        try (
            FileOutputStream fos = new FileOutputStream("Engine.txt");
            ObjectOutputStream oos = new ObjectOutputStream(fos)
        ) {
            oos.writeObject(Storesw1);
            System.out.println("✅ Object serialized successfully");

        } catch (IOException e) {
            e.printStackTrace();
        }

        // ================== DESERIALIZATION ==================
        try (
            FileInputStream fis = new FileInputStream("Engine.txt");
            ObjectInputStream ois = new ObjectInputStream(fis)
        ) {
            Storesw1 store1 = (Storesw1) ois.readObject();

            System.out.println("\n--- After Deserialization ---");
            System.out.println(store1.storeId + " = " + store1.storeName);

            // ❗ Will be null because transient
            System.out.println("Engine: " + store1.engine);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}