package Interface;

public class Car implements Engine,Brake,Media {

	@Override
	public void play() {
	 System.out.println("I play like a Normal car");
		
	}

	@Override
	public void pause() {
		System.out.println("I pause like a Normal car");
		
	}

	@Override
	public void brake() {
		
		System.out.println("I brake like a Normal car");
	}

	@Override
	public void start() {
		
		System.out.println("I start like a Normal car");
	}

	@Override
	public void stop() {
		System.out.println("I stop like a Normal car");
		
	}
	public static void main(String args[]) {
		 Car myCar = new Car();
	        myCar.start();
	        myCar.play();
	        myCar.brake();
	        myCar.pause();
	        myCar.stop();
	}

}
