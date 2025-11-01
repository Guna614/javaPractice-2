package multi;

public class RunnableInterfaceEx {

	public static void main(String[] args) {
		Runnable rn = () -> {
			System.out.println(Thread.currentThread().getName());
		};
		Thread th = new Thread(rn);
		th.start();

	}

}
//this code if we use lambda
//functional interface have only one abstract method
//helps us to write only less code

//function
//precidate
//Supplier
//Consumer

//every interface of there have only one unit function