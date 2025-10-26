package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Application {
    static int attemptCount = 0;
    static String[] carNameArray;

    public static void main(String[] args) {
        inputCarNames();
        inputAttemptCount();
        runRacingcar();
    }

    private static void inputCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carNamesInput = Console.readLine();
        carNameArray = carNamesInput.split(",", -1);

        if (carNamesInput.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }

        for (String carName : carNameArray) {
            if (carName.trim().isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
            }
            if (carName.trim().length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자를 초과할 수 없습니다.");
            }
        }
    }

    private static void inputAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String attemptCountInput = Console.readLine();

        if (attemptCountInput.trim().isEmpty()) {
            throw new IllegalArgumentException("시도 횟수가 입력되지 않았습니다.");
        }

        try {
            attemptCount = Integer.parseInt(attemptCountInput.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        if (attemptCount <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }

    public static void runRacingcar() {
        if (carNameArray == null || carNameArray.length == 0) {
            throw new IllegalStateException("자동차 목록이 비어있습니다.");
        }
        if (attemptCount <= 0) {
            throw new IllegalStateException("시도 횟수가 0 이하입니다.");
        }        
        var cars = new Car[carNameArray.length];
        for (int i = 0; i < cars.length; i++) {
            cars[i] = new Car(carNameArray[i].trim(), 0);
        }

        for (int i = 0; i < attemptCount; i++) {
            for (int j = 0; j < carNameArray.length; j++) {
                cars[j].move();
                System.out.println(cars[j].status());
            }
            System.out.println();
        }

        announceWinner(cars);
    }

    // 우승자 판정 로직
    private static void announceWinner(Car[] cars) {
        // 최종 위치가 가장 큰 자동차들 찾기
        List<Integer> carPositions = new ArrayList<>();
        for (Car car : cars) {
            carPositions.add(car.getPosition());
        }

        int maxPosition = Collections.max(carPositions);

        // 우승자 목록 생성
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }

        String winnersName = String.join(", ", winners);

        // 최종 우승자 발표
        System.out.println("최종 우승자 : " + winnersName);
    }
}