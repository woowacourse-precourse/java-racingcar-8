package racingcar.model;

public class Car implements Comparable<Car> {
    private final static int CAR_NAME_MAX_LENGTH = 5;
    private final static int CAR_REQ_MIN_POWER = 4;
    private final String name;
    private int dashStatus = 0;

    public Car(String name) {
        validateName(name);
        this.name = name;
    }

    public Car(Car car) {
        this.name = car.getName();
        this.dashStatus = car.getDashStatus();
    }

    private void validateName(String name) {
        if (name.length() > CAR_NAME_MAX_LENGTH)
            throw new IllegalArgumentException(ExceptionMessage.INVALID_LENGTH_CAR_NAME.getMessage());
    }

    public void injectedPower(int power) {
        if (power < CAR_REQ_MIN_POWER) return;
        dash();
    }

    private void dash() {
        dashStatus++;
    }

    public String getName() {
        return name;
    }

    public int getDashStatus() {
        return dashStatus;
    }

    @Override
    public int compareTo(Car car) {
        return Integer.compare(this.getDashStatus(), car.getDashStatus());
    }
}
