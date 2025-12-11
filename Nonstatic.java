package javamethods;

public class Nonstatic {
	
	void sayhello() {
		System.out.println("hi (static)");
	}

	public static void main(String[] args) {
		Nonstatic obj = new Nonstatic();
		obj.sayhello();

	}

}
