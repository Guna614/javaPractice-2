package day6;

public class Encap {
	private int number;
	
	//setter
	public void setNumber(int num) {
		if (number > 99) {
			number = num;
		}
		
	}
	//getter
	public int getNumber() {
		return number;
	}
	

}
