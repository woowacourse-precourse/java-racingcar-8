package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Game {

    private List<Car> cars;

    public void run() {
        List<String> carNames = getCarNames();

        int tryCount = getTryCount();

        this.cars = createCars(carNames);

        runRace(tryCount);

        List<String> winners = findWinners(); // 우승자 판별
        printWinners(winners); // 우승자 출력
    }

    private List<String> findWinners() {
        int maxPosition = findMaxPosition();

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    private int findMaxPosition() {
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }

    private List<Car> createCars(List<String> carNames) {
        return carNames.stream()
                .map(Car::new) // 각 이름을 Car 객체로 변환
                .collect(Collectors.toList());
    }

    private void printWinners(List<String> winners) {
        // String.join을 사용해 단독/공동 우승자 모두 처리
        String winnerNames = String.join(", ", winners);
        System.out.println("최종 우승자 : " + winnerNames);
    }

    /**
     * 시도 횟수만큼 레이스를 진행합니다.
     */
    private void runRace(int tryCount) {
        // (다음 단계에서 "실행 결과" 타이틀 출력 추가)
        for (int i = 0; i < tryCount; i++) {
            moveCars();
            printRoundResult();
        }
    }

    private void printRoundResult() {
        for (Car car : cars) {
            String positionStr = convertPositionToHyphens(car.getPosition());
            System.out.println(car.getName() + " : " + positionStr);
        }
        System.out.println(); // 라운드 구분을 위한 빈 줄
    }

    private String convertPositionToHyphens(int position) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < position; i++) {
            sb.append("-");
        }
        return sb.toString();
    }

    private void moveCars() {
        for (Car car : cars) {
            car.move();
        }
    }

    private List<String> getCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉽표(,) 기준으로 구분)");
        String input = Console.readLine();

        List<String> carNames = Arrays.asList(input.split(","));
        validateCarNames(carNames);

        return carNames;
    }

    private void validateCarNames(List<String> names) {
        if(names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }

        for(String name : names) {
            validateNameFormat(name);
        }
    }

    private void validateNameFormat(String name) {
        if(name.isEmpty() || name.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }

        if(name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }

        if(name.contains(" ")) {
            throw new IllegalArgumentException("자동차 이름에 공백이 포함될 수 없습니다.");
        }


    }

    private int getTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();

        return Integer.parseInt(input);
    }

    private void validateTryCount(String input) {
        int number;

        try {
            number = Integer.parseInt(input);
        } catch(NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        if(number <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
}
