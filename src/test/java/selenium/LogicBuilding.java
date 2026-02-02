package selenium;

public class LogicBuilding {

	public static void main(String[] args) {
		Women w = new Women();

		System.out.println(w.name);
		w.rename("sudhar");
		System.out.println(w.name);

	}
}

class Man {

	String name = "sudharsan";

}

class Women extends Man {

	public void rename(String value) {

		name = value;

		switch (name) {
		case "yoga":
			System.out.println("yoga....");
		case "sudhar":
			System.out.println("sudhar....");
		case "srisan":
			System.out.println("srisan....");

		}

	}
}
