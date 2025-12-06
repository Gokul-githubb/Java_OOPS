package Inhertiance;

public class BoxWeight extends Box{
	double weight;
	public BoxWeight(){
		this.weight=-1.0;
	}

//	public BoxWeight(Box old) {
//		super(old);
//		// TODO Auto-generated constructor stub
//	}
	public BoxWeight(Box old,double weight) {
		super(old.l,old.b,old.w);
		// calls the parent class constructor and initialize values for the variables
		this.weight=weight;
		
	}

	public BoxWeight(double l, double b, double w,double weight) {
		super(l, b, w);
		this.weight=weight;
		// TODO Auto-generated constructor stub
	}

	

}
