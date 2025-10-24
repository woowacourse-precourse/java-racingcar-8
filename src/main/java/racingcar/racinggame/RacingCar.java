package racingcar.racinggame;

import java.util.Objects;
import racingcar.racinggame.predicate.MovePredicate;

public class RacingCar {

    public static final int MAX_NAME_LENGTH = 5;

    private final String name;
    private long position;

    public RacingCar(String name, long position) {
        validateName(name);
        this.name = name;
        this.position = position;
    }

    public RacingCar(String name) {
        this(name, 0);
    }

    public void move(MovePredicate movePredicate) {
        if (movePredicate.canMove()) {
            position++;
        }
    }

    public RacingCar copy() {
        return new RacingCar(this.name, this.position);
    }

    public long getPosition() {
        return this.position;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RacingCar racingCar = (RacingCar) o;
        return Objects.equals(name, racingCar.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    private void validateName(String name) {
        if (MAX_NAME_LENGTH < name.length()) {
            throw new IllegalArgumentException("name is too long");
        }
    }
}
