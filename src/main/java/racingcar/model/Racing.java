package racingcar.model;

import java.util.ArrayList;
import java.util.List;

public class Racing {
    private int nowTurn = 0;
    private final int totalTurn;
    private final List<Car> cars;

    public Racing(int totalTurn, List<Car> cars) {
        validateLastTurn(totalTurn);
        this.totalTurn = totalTurn;
        this.cars = cars;
    }

    private void validateLastTurn(int totalTurn) {
        if (totalTurn < 0) throw new IllegalArgumentException(ExceptionMessage.INVALID_TOTAL_TURN.getMessage());
    }

    public void completeTurn() {
        nowTurn++;
    }

    public int getNowTurn() {
        return nowTurn;
    }

    public int getLastTurn() {
        return totalTurn;
    }

    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }

    public List<Car> copyCars() {
        return cars.stream()
                .map(Car::new)
                .toList();
    }

    public Racing selfClone()  {
        List<Car> clonedCars = copyCars();
        return new Racing(totalTurn, clonedCars);
    }
}
