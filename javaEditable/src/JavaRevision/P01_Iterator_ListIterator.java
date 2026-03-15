package JavaRevision;

import java.util.ArrayList;
import java.util.ListIterator;

public class P01_Iterator_ListIterator {

    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);

        ListIterator<Integer> i = a.listIterator();
        while (i.hasNext()) {
            Integer num = i.next();
            System.out.println(num);
            if (num.equals(20)) {
                i.add(99); // Use iterator's add method to add elements
            }
        }
        System.out.println(a);
        while (i.hasPrevious()) {
            Integer num = i.previous();
            if (num.equals(99)) {
                i.remove(); // Use iterator's remove method to remove elements
            }
        }
        System.out.println(a);
    }

}
