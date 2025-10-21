package racingcar.domain.car;

public class Car {

    private static final int RANDOM_FORWARD_NUMBER = 4;

    private final CarName name;
    private final CarDistance distance;

    public Car(final String name) {
        this.name = new CarName(name);
        this.distance = new CarDistance(0);
    }

    public Car(final String name, final Integer distance) {
        this.name = new CarName(name);
        this.distance = new CarDistance(distance);
    }

    public void randomMove(final Integer randomNumber) {
        if (randomNumber >= RANDOM_FORWARD_NUMBER) {
            forward();
        }
    }

    private void forward() {
        distance.forward();
    }

    public String getName() {
        return name.getValue();
    }

    public Integer getDistance() {
        return distance.getValue();
    }

    @Override
    public final boolean equals(final Object o) {
        if (!(o instanceof final Car car)) {
            return false;
        }

        return name.equals(car.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        final String distanceLine = "-".repeat(distance.getValue());

        return name.getValue() + " : " + distanceLine;
    }
}
