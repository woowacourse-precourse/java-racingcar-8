package domain;

import java.util.Objects;

public class RacingCar {

    private final String name;
    private Integer forwardDistance;

    public RacingCar(String name) {
        this.name = name;
        this.forwardDistance = 0;
    }

    public String getName() {
        return name;
    }

    public Integer getForwardDistance() {
        return forwardDistance;
    }

    public void setForwardDistance(Integer forwardDistance) {
        this.forwardDistance = forwardDistance;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        RacingCar racingCar = (RacingCar) o;
        return forwardDistance.equals(racingCar.forwardDistance) &&
                name.equals(racingCar.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, forwardDistance);
    }
}
