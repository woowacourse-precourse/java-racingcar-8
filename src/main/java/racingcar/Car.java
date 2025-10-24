package racingcar;

public class Car {
    private int location;
    private String name;

    public Car(String name) {
        this.name = name;
        this.location=0;
    }

    public void forward(){
        this.location++;
    }
