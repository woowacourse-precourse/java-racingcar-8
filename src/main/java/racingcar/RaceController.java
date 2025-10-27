package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class RaceController {
    private final InputView inputView;
    private final OutputView outputView;

    public RaceController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void startRace() {
        List<Car> cars = initializeCars();
        int raceCount = getRaceCount();

        outputView.printStartMessage();
        runRace(cars, raceCount);

        determineAndPrintWinners(cars);
    }

    // --- 초기화 로직 (입력 및 검증) ---

    private List<Car> initializeCars() {
        String carNamesInput = inputView.inputCarNames();
        return createCars(carNamesInput);
    }

    private List<Car> createCars(String carNamesInput) {
        String[] names = carNamesInput.split(",");
        List<Car> cars = new ArrayList<>();

        for (String name : names) {
            // Car 생성자에서 이름 유효성 검사 (5자 이하)를 수행합니다.
            cars.add(new Car(name.trim()));
        }
        return cars;
    }

    private int getRaceCount() {
        String countInput = inputView.inputRaceCount();
        return parseAndValidateRaceCount(countInput);
    }

    private int parseAndValidateRaceCount(String countInput) {
        try {
            int count = Integer.parseInt(countInput);
            if (count <= 0) {
                throw new IllegalArgumentException("[ERROR] 시도 횟수는 양수여야 합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수는 숫자여야 합니다.");
        }
    }

    // --- 경주 실행 로직 ---

    private void runRace(List<Car> cars, int count) {
        for (int i = 0; i < count; i++) {
            runOneRound(cars);
            outputView.printRoundResult(cars);
        }
    }

    private void runOneRound(List<Car> cars) {
        for (Car car : cars) {
            moveCar(car);
        }
    }

    private void moveCar(Car car) {
        int randomNumber = Randoms.pickNumberInRange(0, 9);
        car.move(randomNumber);
    }

    // --- 우승자 결정 로직 ---

    private void determineAndPrintWinners(List<Car> cars) {
        int maxPosition = findMaxPosition(cars);
        List<String> winnerNames = findWinnersByPosition(cars, maxPosition);
        outputView.printFinalWinners(winnerNames);
    }

    private int findMaxPosition(List<Car> cars) {
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }

    private List<String> findWinnersByPosition(List<Car> cars, int maxPosition) {
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}