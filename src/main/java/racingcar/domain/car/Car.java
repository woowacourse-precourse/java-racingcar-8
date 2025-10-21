package racingcar.domain.car;

public class Car {
    private final Name name;
    private MoveCount moveCount;

    public Car(String name) {
        this.name = new Name(name);
        this.moveCount = new MoveCount(0);
    }

    public void move() {
        this.moveCount = moveCount.increase();
    }

    public Name getName() {
        return name;
    }

    public MoveCount getMoveCount() {
        return moveCount;
    }
    public String name() {
        return getName().getName();
    }
    public int moveCount() {
        return getMoveCount().getCount();
    }
}
