package Iterable;

import java.util.Iterator;

class iterator3 implements Iterable<String> {

	private String [] data = {"amit","sumit"};
	
	@Override
	public Iterator<String> iterator(){
		//return new Iterator<String>() {  //1
		return new MyIterator();
	}
	
	//inner class for iterator
	private class MyIterator implements Iterator<String>{
		
		private int index = 0;
		
		@Override
		public boolean hasNext() {
			System.out.println("hasNext() called with index: " + index);
			return index < data.length;
		}
		
		@Override
		public String next() {
			System.out.println("next() called, returning: " + data[index]);
			return data[index++];
		}
	}
	
}

	public class iterator2 {
		public static void main(String [] args) {
			
			iterator3 it = new iterator3();
			
			for(String name : it) {
				System.out.println(name);
			}
		}
	}


