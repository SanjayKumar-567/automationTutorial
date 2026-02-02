package selenium;

public class TypesOfVariable {

	// this is instance variable

	String name = "sudhar";

	public static void main(String[] args) {

		TypesOfVariable tvariable = new TypesOfVariable();

		System.out.println(tvariable.name);

		tvariable.man();

		tvariable.fn();

	}

	void man() {
		System.out.println(name);
	}

	void fn() {
//		Declared inside a method and accessible only within that method.
//		Example from your fn() method:
		String nickname = "sanjay";
		System.out.println(nickname);
		System.out.println(name);

	}

}
