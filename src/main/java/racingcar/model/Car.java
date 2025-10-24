package racingcar.model;

public class Car {
    private final String name;
    private StringBuilder distance;

    Car(String name) {
        validate(name);
        this.name = name;
        distance = new StringBuilder("");
    }

    public String getName() {
        return name;
    }

    private void validate(String name) {
        if (name.length() > 5 || name.isEmpty()) {
            throw new IllegalArgumentException("이름은 1~5자까지");
        }
    }

    public void moveOrPause(int number) {
        if (number >= 4) {
            distance.append("-");
        }
    }

    public String getDistance(){
        return distance.toString();
    }
}
