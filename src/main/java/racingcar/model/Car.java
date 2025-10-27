package racingcar.model;

public class Car {
	
	private final String name;
	private int go;
	
	public Car(String name) {
		this.name = name;
		this.go = 0;
	}
	
	public void move() {
		this.go++;
	}
	
	public String getName() { return name; }
	public int getGo() { return go;}

}
