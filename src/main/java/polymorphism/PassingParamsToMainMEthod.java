package polymorphism;

public class PassingParamsToMainMEthod {

	public static void main(String[] a) {
		// TODO Auto-generated method stub
		for(String ele:a) {
			System.out.println(ele);
		}
		
		System.out.println("length of data: " + a.length);
	}
}

//process
//right click -> run as -> run configurations -> 
//main class search and select the main class -> and got to arguments 
// program argumens pass string by giving space as many as we want can be passed