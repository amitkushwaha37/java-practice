package Java8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class ListItems{
	private int key;
	private String value;
	
	public ListItems(int key, String value) {
		this.key = key;
		this.value = value;
	}
	
	public String getValue() {
		return value;
	}
	
	public int getKey() {
		return key;
	}
}
public class LambdaExpressions {

	public static void main(String[] args) {
		
		List<ListItems> list = new ArrayList<ListItems>();
		list.add(new ListItems(1, "I"));
		list.add(new ListItems(2, "Love"));
        list.add(new ListItems(3, "Geeks"));
        list.add(new ListItems(4, "For"));
        list.add(new ListItems(5, "Geeks"));
        
        Map<Integer, String> map = new HashMap<Integer, String>();
        
        list.forEach(
        		(n) -> {map.put(n.getKey(), n.getValue());
        			}
        		);
        
        System.out.println(map);
	}

}
