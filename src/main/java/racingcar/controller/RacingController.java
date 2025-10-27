package racingcar.controller;

import racingcar.view.ConsoleInput;
import racingcar.view.ConsoleOutput;
import racingcar.domain.Car;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;


public class RacingController {

    private final ConsoleInput input;
    private final ConsoleOutput output;

    public RacingController(ConsoleInput input, ConsoleOutput output) {
        this.input = input;
        this.output = output;
    }

    public void run() {
        output.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String rawNames = input.readLine();

        List<String> carNames = splitByCommaAndTrim(rawNames);

        output.println("시도할 횟수는 몇 회인가요?");
        String rawTryCount = input.readLine();
        int tryCount = toIntStrict(rawTryCount);

        List<Car> cars = createCars(carNames);

        output.println("실행 결과");
        runRoundsAndPrint(cars, tryCount);

        printWinners(cars);
    }

    private List<String> splitByCommaAndTrim(String raw) {
        List<String> result = new ArrayList<>();

        if (raw == null) {
            throw new IllegalArgumentException("자동차 이름 입력이 비어있습니다.");
        }

        String[] parts = raw.split(",");
        for (int i = 0; i < parts.length; i++) {
            String name = parts[i];
            if (name == null) {
                name = "";
            }

            String trimmed = name.trim();

            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
            }

            if (trimmed.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 1~5자만 가능합니다.");
            }

            result.add(trimmed);
        }

        return result;
    }

    private int toIntStrict(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("시도 횟수 입력이 비어있습니다.");
        }

        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("시도 횟수 입력이 비어있습니다.");
        }

        int value;
        try {
            value = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        if (value <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 숫자여야 합니다.");
        }

        return value;
    }

    private List<Car> createCars(List<String> names) {
        List<Car> cars = new ArrayList<>();
        for (int i = 0; i < names.size(); i++) {
            cars.add(new Car(names.get(i)));
        }
        return cars;
    }

    private void runRoundsAndPrint(List<Car> cars, int tryCount) {
        for (int round = 0; round < tryCount; round++) {
            for (int i = 0; i < cars.size(); i++) {
                Car car = cars.get(i);
                int n = Randoms.pickNumberInRange(0, 9); // 0~9
                if (n >= 4) {
                    car.moveForward();
                }
            }

            for (int i = 0; i < cars.size(); i++) {
                Car car = cars.get(i);
                output.println(formatStatusLine(car));
            }

        }
    }

    private String formatStatusLine(Car car) {
        int position = car.getPosition();
        String bars = "-".repeat(position);
        return car.getName() + " : " + bars;
    }

    private void printWinners(List<Car> cars) {
        int max = 0;
        for (int i = 0; i < cars.size(); i++) {
            int pos = cars.get(i).getPosition();
            if (pos > max) {
                max = pos;
            }
        }

        List<String> winnerNames = new ArrayList<>();
        for (int i = 0; i < cars.size(); i++) {
            if (cars.get(i).getPosition() == max) {
                winnerNames.add(cars.get(i).getName());
            }
        }

        String joined = String.join(", ", winnerNames);
        output.println("최종 우승자 : " + joined);
    }
}
