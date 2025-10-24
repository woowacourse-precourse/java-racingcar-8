package racingcar;

import java.util.List;
import java.util.ArrayList;

public class Racing {

    private final List<Car> cars;
    private final int count;


    // 입력받은 데이터
    public Racing(String carNamesInput, int count) {
        this.cars = createCars(carNamesInput);
        this.count = count;
    }

    // Car 객체생성
    private List<Car> createCars(String carNamesInput) {
        List<Car> carList = new ArrayList<>();

        String[] names = carNamesInput.split(",");
        for (String name : names) {
            carList.add(new Car(name.trim()));
        }
        return carList;
    }

    // 경주 진행
    public void start() {
        System.out.println("\n실행 결과");

        for (int i = 0; i < this.count; i++) {

            moveAllCars();

            printRoundResult();
        }

        printFinalWinners();
    }


    private void moveAllCars() {
        MoveOrNot mover = new MoveOrNot();
        for (Car car : cars) { // depth 1
            car.move(mover);
        }
    }

    // 우승자 결정
    private int findMaxPosition() {
        int maxPosition = 0;

        // fori 사용 (요청에 따라)
        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }


    private List<String> getWinnerNames(int maxPosition) {
        List<String> winnerNames = new ArrayList<>();


        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            if (car.getPosition() == maxPosition) {
                winnerNames.add(car.getName());
            }
        }
        return winnerNames;
    }


    private void printRoundResult() {
        for (Car car : cars) {
            String positionMarker = "-".repeat(car.getPosition());
            System.out.println(car.getName() + " : " + positionMarker);
        }
        System.out.println();
    }


    private void printFinalWinners() {

        int maxPosition = findMaxPosition();
        List<String> winnerNames = getWinnerNames(maxPosition);

        String winners = String.join(", ", winnerNames);
        System.out.println("최종 우승자 : " + winners);
    }
}