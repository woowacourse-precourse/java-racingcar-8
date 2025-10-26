package racingcar;

import racingcar.domain.Car;
import racingcar.service.CarRacingService;
import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {
        CarRacingService carRacingService = new CarRacingService();

        List<Car> cars = readCarNames();
        int trialCount = readTrialCount();

        carRacingService.run(cars, trialCount);
    }

    private static List<Car> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();

        if (input.contains(",,") || input.startsWith(",") || input.endsWith(",")) {
            throw new IllegalArgumentException("자동차 이름은 올바른 형식이어야 합니다.");
        }
        return parseCarNames(input);
    }

    private static List<Car> parseCarNames(String input) {
        List<Car> cars = new ArrayList<>();
        String[] names = input.split(",");
        for (String name : names) {
            if (name == null || input.isBlank()) {
                throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
            }
            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자를 초과할 수 없습니다.");
            }
            cars.add(new Car(name.trim()));
        }
        return cars;
    }

    private static int readTrialCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Integer.parseInt(Console.readLine()); // ✅ 정적 호출
    }
}
