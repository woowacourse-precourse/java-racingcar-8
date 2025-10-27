package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {

    private final List<Car> cars;
    private final int tryCount;

    public RacingGame(String carNamesInput, String tryCountInput) {
        // 시행 횟수
        this.tryCount = validateTryCount(tryCountInput);

        // 이름들로 Car 객체 리스트 생성
        this.cars = createCars(carNamesInput);
    }

    private int validateTryCount(String tryCountInput) {
        int tryCount;

        // 숫자인지 검사
        try {
            tryCount = Integer.parseInt(tryCountInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도할 횟수는 숫자여야 합니다.");
        }

        // 1 이상인지 검사
        if (tryCount < 1) {
            throw new IllegalArgumentException("시도할 횟수는 1 이상이어야 합니다.");
        }
        return tryCount;
    }

    // 쉼표로 구분된 문자열을 받아 Car 객체 리스트 생성
    private List<Car> createCars(String carNamesInput) {
        String[] names = carNamesInput.split(",");
        List<Car> carList = new ArrayList<>();

        for (String name : names) {
            carList.add(new Car(name.trim()));
        }
        return carList;
    }

    // 게임 시작
    public void run() {
        // "실행 결과" 문구 출력
        OutputView.printExecutionHeader();

        // 시도할 횟수만큼 라운드 반복
        for (int i = 0; i < tryCount; i++) {
            runRound();
            OutputView.printRoundResult(cars); // 각 라운드 결과 출력
            OutputView.printNewLine(); // 라운드 사이 줄바꿈
        }
    }

    // 한 라운드 실행
    private void runRound() {
        for (Car car : cars) {
            car.move();
        }
    }

    // 최종 우승자 찾기
    public List<String> getWinnerNames() {
        int maxPosition = findMaxPosition();
        List<String> winnerNames = new ArrayList<>();

        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winnerNames.add(car.getName());
            }
        }
        return winnerNames;
    }

    //자동차 중 최대 Position 찾기
    private int findMaxPosition() {
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }

    public List<Car> getCars() {
        return cars;
    }
}