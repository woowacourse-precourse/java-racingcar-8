package racingcar;

public class Car {
    private int location;
    private final String name;

    private static final int MOVE_THRESHOLD = 4;

    public Car(String name) {
        this.name = name;
        this.location=0;
    }

    public void moveIf(int randomNumber) {
        if (randomNumber >= MOVE_THRESHOLD) {
            location++;
        }
    }

    public String printStatus() {
        return name + " : " + "-".repeat(location);
    }
    

    public int getLocation(){
        return this.location;
    }

    public String getName() {
        return name;
    }

}
