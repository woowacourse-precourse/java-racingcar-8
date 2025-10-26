package racingcar.domain;

public class Distance {
    int distance;

    private Distance(int distance) {
        this.distance = distance;
    }

    public static Distance from(int distance) {
        return new Distance(distance);
    }

    public void increase() {
        distance++;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Distance otherDistance = (Distance) o;
        return distance == otherDistance.distance;
    }

    @Override
    public int hashCode() {
        return distance;
    }
}
