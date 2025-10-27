package racingcar.model;

import java.util.ArrayList;
import java.util.List;

public class Racing {
    public final static int TOTAL_TURN_MINIMUM = 1;
    private int nowTurn = 0;
    private final int totalTurn;
    private final List<Car> cars;

    private Racing(int totalTurn, List<Car> cars) {
        this.totalTurn = totalTurn;
        this.cars = cars;
    }

    private Racing(int nowTurn, int totalTurn, List<Car> cars) {
        this.nowTurn = nowTurn;
        this.totalTurn = totalTurn;
        this.cars = cars;
    }

    public static Racing requestOf(RacingRequest request) {
        String totalTurn = request.totalTurn();
        int totalTurnInt = Integer.parseInt(totalTurn);

        List<Car> cars = CarFactory.create(request);

        return new Racing(totalTurnInt, cars);
    }

    public void completeTurn() {
        nowTurn++;
    }

    public int getNowTurn() {
        return nowTurn;
    }

    public int getTotalTurn() {
        return totalTurn;
    }

    public boolean isProgress() {
        return nowTurn < totalTurn;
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

        return new Racing(nowTurn, totalTurn, clonedCars);
    }
}
