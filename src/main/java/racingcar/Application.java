package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.Car;
import java.util.List;
import java.util.ArrayList;

public class Application {
    public static void main(String[] args) {
        // 1. 자동차 이름 입력 받기
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carNamesInput = Console.readLine();

        // 2. 쉼표로 분리
        String[] carNames = carNamesInput.split(",");

        // 3. Car 객체들 생성
        List<Car> cars = new ArrayList<>();
        for (String carName : carNames) {
            cars.add(new Car(carName));
        }

        // 4. 시도 횟수 입력 받기
        System.out.println("시도할 횟수는 몇 회인가요?");
        String roundInput = Console.readLine();
        int roundCount = validateAndParseRoundCount(roundInput);

        // 5. 게임 시작 메시지 출력
        System.out.println();
        System.out.println("실행 결과");

        // 6. 게임 진행 (라운드별)
        for (int round = 0; round < roundCount; round++) {
            playRound(cars);
            printRoundResult(cars);
        }

        // 7. 우승자 결정 및 출력
        List<String> winners = findWinners(cars);
        printWinners(winners);
    }

    // 시도 횟수 검증 메서드
    private static int validateAndParseRoundCount(String input) {
        try {
            int roundCount = Integer.parseInt(input);
            if (roundCount < 0) {
                throw new IllegalArgumentException();
            }
            return roundCount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }

    // 한 라운드 게임 진행 메서드
    private static void playRound(List<Car> cars) {
        for (Car car : cars) {
            if (shouldMoveForward()) {
                car.moveForward();
            }
        }
    }

    // 전진 여부 판단 메서드 (랜덤 값 4 이상이면 전진)
    private static boolean shouldMoveForward() {
        int randomValue = Randoms.pickNumberInRange(0, 9);
        return randomValue >= 4;
    }

    // 라운드 결과 출력 메서드
    private static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            String progress = "-".repeat(car.getPosition());
            System.out.println(car.getName() + " : " + progress);
        }
        System.out.println(); // 라운드 간 빈 줄
    }

    // 우승자 찾기 메서드
    private static List<String> findWinners(List<Car> cars) {
        int maxPosition = findMaxPosition(cars);

        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }
        return winners;
    }

    // 최대 이동 거리 찾기 메서드
    private static int findMaxPosition(List<Car> cars) {
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }

    // 우승자 출력 메서드
    private static void printWinners(List<String> winners) {
        String winnersString = String.join(", ", winners);
        System.out.println("최종 우승자 : " + winnersString);
    }
}