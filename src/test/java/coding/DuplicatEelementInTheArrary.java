package coding;

import java.util.HashSet;

public class DuplicatEelementInTheArrary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// int[] num = { 2, 46, 8, 10 ,2};
		String[] num = { "str", "sk", "str" };
		boolean flag = false;

//approch1
		/*
		 * HashSet temp = new HashSet();
		 * 
		 * for (int tem : num) {
		 * 
		 * // System.out.println(temp.add(tem));//
		 * 
		 * if (temp.add(tem) == false) {
		 * System.out.println("duplicate element in the arrar is " + tem);
		 *  flag = true;
		 * }
		 * 
		 * } if (flag == false) {
		 * System.out.println("no duplicate elements are found in  the array");
		 * 
		 * }
		 */

		for (int i = 0; i < num.length; i++) {

			for (int j = i + 1; j < num.length; j++) {
				if (num[i] == num[j]) {
					System.out.println("duplicate element found in the array is  " + num[j]);
				}

			}

		}

	}
}
