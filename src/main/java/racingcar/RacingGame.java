package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class RacingGame {
    public void start() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String[] carNames = InputHandler.getCarNames(Console.readLine());

        System.out.println("시도할 횟수를 입력하세요.(양의 정수만 가능)");
        int tryCount = InputHandler.getTryCount(Console.readLine());

        System.out.println("\n실행 결과");

        // 레이싱 구현
        RaceController raceController = new RaceController(carNames);
        raceController.run(tryCount);
    }
}
