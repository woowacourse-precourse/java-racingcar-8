package racingcar;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.Car;
import java.util.List;
import java.util.ArrayList;

public class Application {
    public static void main(String[] args) {

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carNamesInput = Console.readLine();

        String[] carNames = carNamesInput.split(",");

        List<Car> cars = new ArrayList<>();
        for (String carName : carNames) {
            cars.add(new Car(carName));
        }

        System.out.println("시도할 횟수는 몇 회인가요?");
        String roundInput = Console.readLine();
        int roundCount = validateAndParseRoundCount(roundInput);

        System.out.println("생성된 자동차 수: " + cars.size());
        System.out.println("시도 횟수: " + roundCount);
    }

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
}