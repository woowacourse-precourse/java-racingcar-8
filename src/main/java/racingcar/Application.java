package racingcar;

import java.util.ArrayList;
import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String rawNames = camp.nextstep.edu.missionutils.Console.readLine();

        if (rawNames == null || rawNames.isBlank()) {
            throw new IllegalArgumentException("자동차 이름이 비어 있습니다.");
        }

        String[] nameTokens = rawNames.split(",");
        List<Car> cars = new ArrayList<>();
        for (String token : nameTokens) {
            String name = token.trim();
            if (name.isEmpty()) {
                throw new IllegalArgumentException("빈 이름은 허용되지 않습니다.");
            }
            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다: " + name);
            }
            cars.add(new Car(name));
        }

        System.out.println("시도할 횟수는 몇 회인가요?");
        String rawAttempts = camp.nextstep.edu.missionutils.Console.readLine();

        int attempts;
        try {
            attempts = Integer.parseInt(rawAttempts.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
        if (attempts <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        }

        System.out.println();
        System.out.println("실행 결과");

        for (int i = 0; i < attempts; i++) {
            for (Car car : cars) {
                int randomNumber = Randoms.pickNumberInRange(0, 9);
                if (randomNumber >= 4) {
                    car.move();
                }
            }

            for (Car car : cars) {
                System.out.println(car.getName() + " : " + car.getPositionBar());
            }

            if (i < attempts - 1) {
                System.out.println();
            }
        }

        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }

        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }

        System.out.println();
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}

class Car {
    private final String name;
    private int position;

    public Car(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("자동차 이름이 비어 있습니다.");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다: " + name);
        }
        this.name = name;
        this.position = 0;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void move() {
        position++;
    }

    public String getPositionBar() {
        return "-".repeat(position);
    }
}
