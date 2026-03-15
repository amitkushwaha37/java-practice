package Arrays;

import java.util.Arrays;

public class P10_InsertionArray {

	int arr[] = {};

	public static void main(String[] args) {

		P10_InsertionArray insertionArray = new P10_InsertionArray();

		insertionArray.add(10);
		insertionArray.add(20);
		insertionArray.firstadd(9);
		insertionArray.midAdd(15, 2);
		System.out.println(insertionArray);
	}

	public void firstadd(int num) {
		int b[] = new int[arr.length + 1];
		b[0] = num;
		for (int i = 0; i < arr.length; i++) {
			b[i + 1] = arr[i];
		}
		arr = b;

	}

	public void midAdd(int num, int index) {
		int b[] = new int[arr.length + 1];
		for (int i = 0; i < arr.length; i++) {
			if (i < index) {
				b[i] = arr[i];
			} else {
				b[i + 1] = arr[i];
			}
		}
		b[index] = num;
		arr = b;

	}

	public void add(int num) {
		int b[] = new int[arr.length + 1]; // b={}
		b[b.length - 1] = num; // b={10};
		for (int i = 0; i < arr.length; i++) {
			b[i] = arr[i]; // b={10}; arr[i]={};
		}
		arr = b;
	}

	@Override
	public String toString() {
		String res = "";

		System.out.print("[");
		for (int i = 0; i < arr.length; i++) {
			res = res + arr[i] + " ";
		}
		res = res + "]";
		return res;
	}

}
