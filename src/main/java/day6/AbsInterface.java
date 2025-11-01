package day6;

public interface AbsInterface {
	int number = 20;
	
	void sampleMethod();
	default void defaultMethod(){
		System.out.println("Default method");
	}

}
