package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

public class Game {

    private List<Car> cars;

    public void run() {
        List<String> carNames = getCarNames();

        int tryCount = getTryCount();

        this.cars = createCars(carNames);

        runRace(tryCount);
    }

    private List<Car> createCars(List<String> carNames) {
        return carNames.stream()
                .map(Car::new) // 각 이름을 Car 객체로 변환
                .collect(Collectors.toList());
    }

    /**
     * 시도 횟수만큼 레이스를 진행합니다.
     */
    private void runRace(int tryCount) {
        // (다음 단계에서 "실행 결과" 타이틀 출력 추가)
        for (int i = 0; i < tryCount; i++) {
            moveCars();
            // (다음 단계에서 현재 상태 출력 로직 추가)
        }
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
