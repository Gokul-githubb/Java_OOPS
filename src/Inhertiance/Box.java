package Inhertiance;

public class Box {
	double l;
	double b;
	double w;
	
    Box(){
    	this.l=-1.0;
    	this.b=-1.0;
    	this.w=-1.0;
    }
	public Box(double l, double b, double w) {
		super();
		this.l = l;
		this.b = b;
		this.w = w;
	}
	
	Box(Box old){
		this.l=old.l;
		this.b=old.b;
		this.w=old.w;
	}


	public void information() {
		System.out.println("Running the Box");
	}

}
