package racingcar.model;

public class Car {

    private static final Integer MOVEMENT_DISTANCE = 1;
    private final String driverName;
    private Integer currentDistance;
    private final Engine engine;

    public Car(String name) {
        this.driverName = name;
        this.currentDistance = 0;
        this.engine = new Engine();
    }

    public static Car createCarForTest(String name, Integer currentDistance) {
        return new Car(name, currentDistance);
    }

    private Car(String name, Integer currentDistance) {
        this.driverName = name;
        this.currentDistance = currentDistance;
        this.engine = new Engine();
    }

    public void tryAccelerate() {
        if (engine.checkIgnitionConditionIsMeet()) {
            this.currentDistance += MOVEMENT_DISTANCE;
        }
    }

    public String getDriverName() {
        return this.driverName;
    }

    public Integer getCurrentDistance() {
        return this.currentDistance;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Car{");
        sb.append("driverName='").append(driverName).append('\'');
        sb.append(", currentDistance=").append(currentDistance);
        sb.append('}');
        return sb.toString();
    }
}
