package racingcar;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.model.Car;
import racingcar.domain.model.Race;


import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");

        List<String> cars = List.of(
            Console.readLine()
                .trim()
                .replaceAll(" ", "") // 공백 제거
                .split(",") // 콤마로 차량 이름 분리
        );

        System.out.println("시도할 횟수는 몇 회인가요?");

        int count;
        try {
            count = Integer.parseInt(Console.readLine().trim());

            if (count <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1회 이상이어야 합니다.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        Race race = Race.create(cars, count);
        race.start();

        List<Car> winners = race.getWinners();

        System.out.println("최종 우승자 : " + String.join(
            ", ",
            winners.stream()
                .map(Car::getName)
                .toList()
        ));
    }
}
