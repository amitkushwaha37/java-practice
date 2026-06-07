package Revision_19122025.loop;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class ArraysOccu {

	public static void main(String[] args) {
int [] arr ={3,4,5,6,7,3,4,5,6,0,7,8};
        
        HashMap<Integer,Integer> map = new LinkedHashMap<>();
        
        for(int c: arr){
            map.put(c, map.getOrDefault(c,0) + 1);
            
            if(map.containsKey(c)){
                int count = map.get(c) +1;
                map.put(c, count);
            }else{
                map.put(c,0);
            }
        }
        
        System.out.println(map);
	}

}
