package racingcar.model;

public class Car {
    private final String name;
    private String distance = "";

    public Car(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getDistance() {
        return distance;
    }

    public void setDistance(){
        distance += "-";
    }
}
