package practiceEncapsulation;

public class ThisKeyword { //to use same name as class and loacal vairables can use this keyword
	int x, y, a, b;
	void setData(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	void diaplay() {
		System.out.println(x+ " " +y);
	}
	
	void getData(int a , int b) {
		this.a = a;
		this.b = b;
	}
	
	void show() {
		System.out.println(a+ " " +b);
	}
	
	public static void main(String[] args) {
		ThisKeyword th = new ThisKeyword();
		th.setData(10, 20);
		th.diaplay();
		th.getData(5, 15);;
		th.show();
	}
}
