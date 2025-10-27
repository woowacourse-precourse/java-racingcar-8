package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class InputView {
    private InputView() {}

    public static List<Car> readCars() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String line = Console.readLine();
        return parseCarNames(line);
    }

    // 파싱(검증 포함)
    public static List<Car> parseCarNames(final String line) {
        if (line == null || line.trim().isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 자동차 이름을 입력해야 합니다.");
        }
        String[] tokens = Arrays.stream(line.split(","))
                .map(String::trim)
                .toArray(String[]::new);

        List<Car> cars = new ArrayList<>();
        for (String name : tokens) {
            cars.add(new Car(name)); // Car가 1~5자 검증
        }
        if (cars.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 유효한 자동차 이름이 없습니다.");
        }
        return cars;
    }

    // 시도 횟수 읽기/파싱
    public static int readAttempts() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String line = Console.readLine();
        return parseAttempts(line);
    }

    public static int parseAttempts(final String line) {
        try {
            int n = Integer.parseInt(line.trim());
            if (n < 1) throw new NumberFormatException();
            return n;
        } catch (Exception e) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수는 1 이상의 정수여야 합니다.");
        }
    }
}
