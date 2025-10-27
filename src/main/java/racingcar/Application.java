package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        String carNamesInput = getCarNamesInput();
        List<Car> cars = createCarsFromInput(carNamesInput);

        String attemptCountInput = getAttemptCountInput();
        int attemptCount = parseAndValidateAttemptCount(attemptCountInput);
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

        // "배열 대신 컬렉션을 사용", Java API(stream) 적극 활용
        return Arrays.stream(names)
                .map(Application::validateAndCreateCar)
                .collect(Collectors.toList());
    }

    private static void validateCarNamesNotEmpty(String carNamesInput) {
        // 이름이 아예 비어있는 경우 ("")
        if (carNamesInput.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }
    }

    private static Car validateAndCreateCar(String name) {
        validateNameLength(name);
        return new Car(name); // 검증과 동시에 Car 객체 생성
    }

    private static void validateNameLength(String name) {
        // 쉼표(,) 사이가 비어있는 경우 (e.g., ",,pobi")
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

        return count; // 검증 후 int 타입으로 반환
    }

    private static void validateAttemptCountNumeric(String attemptCountInput) {
        // 시도 횟수가 비어있는 경우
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
        // 시도 횟수가 0인 경우
        if (count < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        }
    }
}