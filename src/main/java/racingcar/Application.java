package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        String carNamesInput = getCarNamesInput();
        List<Car> cars = createCarsFromInput(carNamesInput);

        String attemptCountInput = getAttemptCountInput();
        int attemptCount = parseAndValidateAttemptCount(attemptCountInput);

        System.out.println("\n실행 결과");
        runRacingGame(cars, attemptCount);

        printFinalWinners(cars); // --- 최종 우승자 출력 로직 추가 ---
    }

    private static String getCarNamesInput() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Console.readLine();
    }

    private static String getAttemptCountInput() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Console.readLine();
    }

    // --- 자동차 생성 및 검증 로직 ---

    private static List<Car> createCarsFromInput(String carNamesInput) {
        validateCarNamesNotEmpty(carNamesInput);
        String[] names = carNamesInput.split(",");

        return Arrays.stream(names)
                .map(Application::validateAndCreateCar)
                .collect(Collectors.toList());
    }

    private static void validateCarNamesNotEmpty(String carNamesInput) {
        if (carNamesInput.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }
    }

    private static Car validateAndCreateCar(String name) {
        validateNameLength(name);
        return new Car(name);
    }

    private static void validateNameLength(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }

    // --- 시도 횟수 파싱 및 검증 로직 ---

    private static int parseAndValidateAttemptCount(String attemptCountInput) {
        validateAttemptCountNumeric(attemptCountInput);

        int count = Integer.parseInt(attemptCountInput);
        validateAttemptCountRange(count);

        return count;
    }

    private static void validateAttemptCountNumeric(String attemptCountInput) {
        if (attemptCountInput.isEmpty()) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        }
        for (char c : attemptCountInput.toCharArray()) {
            validateIsDigit(c);
        }
    }

    private static void validateIsDigit(char c) {
        if (!Character.isDigit(c)) {
            throw new IllegalArgumentException("시도 횟수는 숫자만 가능합니다.");
        }
    }

    private static void validateAttemptCountRange(int count) {
        if (count < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        }
    }

    // --- 레이싱 로직 ---

    private static void runRacingGame(List<Car> cars, int attemptCount) {
        for (int i = 0; i < attemptCount; i++) {
            runSingleRound(cars);
            printRoundResult(cars);
        }
    }

    private static void runSingleRound(List<Car> cars) {
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(0, 9);
            car.tryMove(randomNumber);
        }
    }

    // --- 출력 로직 ---

    private static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            String positionBar = generatePositionBar(car.getPosition());
            System.out.println(car.getName() + " : " + positionBar);
        }
        System.out.println();
    }

    private static String generatePositionBar(int position) {
        StringBuilder bar = new StringBuilder();
        for (int i = 0; i < position; i++) {
            bar.append("-");
        }
        return bar.toString();
    }

    // --- 최종 우승자 결정 및 출력 ---

    /**
     * 4. 출력 - 최종 우승자 출력
     */
    private static void printFinalWinners(List<Car> cars) {
        List<String> winnerNames = findWinners(cars);
        String winnerString = String.join(", ", winnerNames); // 공동 우승자 처리
        System.out.println("최종 우승자 : " + winnerString);
    }

    /**
     * 4. 출력 - 최종 우승자 결정 (가장 멀리 이동한 자동차)
     */
    private static List<String> findWinners(List<Car> cars) {
        int maxPosition = findMaxPosition(cars);

        // Java API(stream)를 활용하여 maxPosition과 동일한 모든 우승자를 찾음
        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    private static int findMaxPosition(List<Car> cars) {
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }
}