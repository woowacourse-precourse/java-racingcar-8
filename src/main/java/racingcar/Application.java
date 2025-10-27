package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String nameString = Console.readLine();
        String[] names = nameString.split(",");

        ArrayList<Car> carList = new ArrayList<>();
        for (String name: names) {
            carList.add(new Car(name));
        }

        try {
            carList.forEach(nameItem -> {
                if (nameItem.getName().length() > 5) {
                    throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다: " + nameItem);
                }
            });
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());
            System.exit(1);
        }

        int times = 0;
        try {
            System.out.println("시도할 횟수는 몇 회인가요?");
            times = Integer.parseInt(Console.readLine());
            System.out.println();

            if (times < 0) {
                throw new IllegalArgumentException("[ERROR] 이동 횟수는 0 이상이어야 합니다.");
            }
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("[ERROR] 이동 횟수는 숫자만 입력 가능합니다.");
        }

        System.out.println("실행 결과");
        for (int i = 0; i < times; i++) {
            for (Car car : carList) {
                car.LetsGoForward();
                car.printMyPosition();
            }
            System.out.println();
        }

        int maxPosition = carList.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        String[] winnerList =
                carList.stream()
                        .filter(car -> car.getPosition() == maxPosition)
                        .map(Car::getName)
                        .toArray(String[]::new);

        System.out.println("최종 우승자 : " + String.join(", ", winnerList));
    }
}
