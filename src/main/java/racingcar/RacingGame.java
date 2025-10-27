package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class RacingGame {

    public void start() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String inputNames = Console.readLine();
        List<Car> cars = InputHandler.createCars(inputNames);

        System.out.println("시도할 횟수는 몇 회인가요?");
        int attempts = InputHandler.parseAttempts(Console.readLine());

        System.out.println("\n실행 결과");
        for (int i = 0; i < attempts; i++) {
            cars.forEach(Car::move);
            OutputView.printRaceResult(cars);
            System.out.println();
        }

        OutputView.printWinners(cars);
    }

}