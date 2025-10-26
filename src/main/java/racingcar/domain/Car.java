package racingcar.domain;

import racingcar.domain.util.NumberGenerator;

public class Car {
    private static final int MOVABLE_NUMBER = 4;

    private final CarName name;
    private final Distance distance;
    private final NumberGenerator numberGenerator;

    private Car (CarName name, Distance distance, NumberGenerator numberGenerator) {
        this.name = name;
        this.distance = distance;
        this.numberGenerator = numberGenerator;
    }

    public static Car create(CarName name, Distance distance, NumberGenerator numberGenerator) {
        return new Car(name, distance, numberGenerator);
    }

    public void move() {
        if(numberGenerator.generate() >= MOVABLE_NUMBER ) {
            distance.increase();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return name.equals(car.name) && distance.equals(car.distance);
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + distance.hashCode();
        return result;
    }
}
