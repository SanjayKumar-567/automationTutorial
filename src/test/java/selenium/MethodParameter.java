package selenium;

import java.util.ArrayList;
import java.util.List;

public class MethodParameter {

	List<String> items = new ArrayList<>(List.of("a", "b", "c"));

	public static void main(String[] args) {

		MethodParameter m = new MethodParameter();

		m.fn(m.items, "a");

	}

	void fn(List<String> item, String alpha) {

		List<String> arr = new ArrayList<>(List.of("su", "hh"));

		for (String value : item) {

			if (value != alpha) {
				arr.add(value);

			}

		}
		

		switch (alpha) {
		case "a":
			System.out.println("a is running");

			break;
		case "b":
			System.out.println("b is running");

			break;
		case "c":
			System.out.println("c is running");

			break;

		default:
			System.out.println("default is running");
			break;
		}

		System.out.println(arr);

	}

}
