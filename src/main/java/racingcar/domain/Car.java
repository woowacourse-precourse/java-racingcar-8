package racingcar.domain;

import java.text.MessageFormat;

public class Car implements Comparable<Car> {
    private static final String VISUALIZED_DASH = "-";
    public final static int NAME_MAX_LENGTH = 5;
    private final static int REQ_MIN_POWER = 4;
    private final String name;
    private int dashStatus = 0;

    public Car(String name) {
        this.name = name;
    }

    public Car(Car car) {
        this.name = car.getName();
        this.dashStatus = car.getDashStatus();
    }

    public void tryDash(int power) {
        if (power < REQ_MIN_POWER) return;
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
        return Integer.compare(this.dashStatus, car.dashStatus);
    }

    @Override
    public String toString() {
        String visualizeStatus = VISUALIZED_DASH.repeat(dashStatus);

        return MessageFormat.format("{0} : {1}", name, visualizeStatus);
    }
}
