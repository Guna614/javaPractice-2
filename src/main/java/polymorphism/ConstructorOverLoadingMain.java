package polymorphism;

public class ConstructorOverLoadingMain {
	public static void main(String[] args) {
		BoxExampleForConstructorOverloading box = new BoxExampleForConstructorOverloading();
//		BoxExampleForConstructorOverloading box = new BoxExampleForConstructorOverloading(10.0, 10.0, 10.0);
//		BoxExampleForConstructorOverloading box = new BoxExampleForConstructorOverloading(10.0);
		System.out.println(box.volume());
	}
}
