package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carNames = Console.readLine();
        List<Car> carsList = new ArrayList<>();
        for (String carName : carNames.split(",")) {
            carsList.add(new Car(carName));
        }
        Cars cars = new Cars(carsList);

        System.out.println("시도할 횟수는 몇 회인가요?");
        int reps = Integer.parseInt(Console.readLine());
        if (reps < 1) {
            throw new IllegalArgumentException("시도 횟수는 1회 이상이어야 합니다.");
        }

        System.out.println("실행 결과");
        for (int i = 0; i < reps; i++) {
            cars.moveCars();
            cars.printCars();
        }

        int longest = cars.getLongestDistance();
        List<String> winners = cars.getWinners(longest);

        System.out.println("최종 우승자 : " + String.join(",", winners));
    }
}
