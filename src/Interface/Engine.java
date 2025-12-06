package Interface;

public interface Engine {
	// Multiple Interface can be extended or implements 
	//Static interface methods should always have a body. those methods can be called via interface name.
	static final int PRICE=50000;
	default void start() {};
	void stop();
}
