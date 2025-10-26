package racingcar.domain;

public class Position implements Comparable<Position>{
    private int value;

    public Position() {
        this.value = 0;
    }

    public void move() {
        this.value++;
    }

    public String asDashes() {
        return "-".repeat(this.value);
    }

    @Override
    public int compareTo(Position other) {
        return Integer.compare(this.value, other.value);
    }
}
