package array;

import java.util.Arrays;

public class AttodationOfTwoArray {

	public static void main(String[] args) {
		int[] arr1 = { 1,2,3,4,5 };
		int[] arr2 = { 6,7,8,9,10};
	
		
		if(arr1.length!=arr2.length) {
			throw new IllegalArgumentException( "Arrays must be of the same length for element-wise addition");
		}

		int[] add = new int[arr1.length];
		 // int[] sumArray = new int[arr1.length];

		for (int i = 0; i < arr1.length; i++) {

			add[i] = arr1.length + arr2.length;

		}
		System.out.println(Arrays.toString(add));


	}

}
