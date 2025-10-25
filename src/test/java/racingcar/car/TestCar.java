package racingcar.car;

import java.util.Objects;

/**
 * test only object
 */
public class TestCar implements Car {
    private int calledTimesOfRun = 0;
    private boolean shouldMove; //true라면 run호출시 한칸 움직임, false라면 run호출시 정지
    private int position = 0;
    private final String name;

    public TestCar(String name, int initialPosition, boolean shouldMove) {
        this.name = name;
        this.position = initialPosition;
        this.shouldMove = shouldMove;
    }

    @Override
    public void run() {
        calledTimesOfRun++;
    }

    @Override
    public int getPosition() {
        return position;
    }

    @Override
    public String getName() {
        return name;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void setShouldMove(boolean shouldMove) {
        this.shouldMove = shouldMove;
    }

    public int getCalledTimesOfRun() {
        return calledTimesOfRun;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TestCar that = (TestCar) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}
