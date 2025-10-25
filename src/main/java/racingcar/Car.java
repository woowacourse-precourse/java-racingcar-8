package racingcar;

public class Car {
    private int location;
    private final String name;

    public Car(String name) {
        this.name = name;
        this.location=0;
    }

    public void forward(){
        this.location++;
    }
    

    public int getLocation(){
        return this.location;
    }

    public String getName() {
        return name;
    }

}
