package racingcar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RacingManager {
    private final List<Car> cars;

    public RacingManager(String carNamesInput) {
        this.cars = createCars(carNamesInput);
    }

    // 진행

    public void startRace(int count, OutputWriter outputWriter) {
        System.out.println("\n실행 결과");
        for (int i = 0; i < count; i++) {
            moveAllCars();
            outputWriter.printRoundResult(this.cars);
        }
    }

    // 움직임 관리
    private void moveAllCars() {
        MoveOrNot mover = new MoveOrNot();
        for (Car car : cars) {
            car.move(mover);
        }
    }

    // Car 객체 생성
    private List<Car> createCars(String carNamesInput) {
        List<Car> carList = new ArrayList<>();
        String[] names = carNamesInput.split(",");

        for (String name : names) {
            carList.add(new Car(name.trim()));
        }
        return carList;
    }

    // 우승자 판별
    public List<String> getWinnerNames() {
        FinalWinner winnerCalculator = new FinalWinner();
        return winnerCalculator.getWinners(this.cars);
    }

    public List<Car> getCars() {
        return cars;
    }
}