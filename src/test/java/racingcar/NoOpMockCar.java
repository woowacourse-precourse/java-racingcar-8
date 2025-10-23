package racingcar;

import racingcar.car.Car;

public class NoOpMockCar implements Car {
    private int calledTimesOfRun = 0;
    private int position = 0;
    private final String name;

    public NoOpMockCar(String name, int initialPosition) {
        this.name = name;
        this.position = initialPosition;
    }

    public void setPosition(int position) {
        this.position = position;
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

    public int getCalledTimesOfRun() {
        return calledTimesOfRun;
    }
}
