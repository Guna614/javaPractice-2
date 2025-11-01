package polymorphism;

public class BoxExampleForConstructorOverloading {
	double width, height, depth;
	
	BoxExampleForConstructorOverloading(){//1
		height = width = depth = 0;
	}
	
	BoxExampleForConstructorOverloading(double w, double h, double d){//2
		height = h;
		width = w;
		depth = d;
	}
	
	BoxExampleForConstructorOverloading(double len){//3
		height = width = depth = len;
	}
	
	//create a method to return the value
	double volume() {
		return (height * depth * width);
	}
}
