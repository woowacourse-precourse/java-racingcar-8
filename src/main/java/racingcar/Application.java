package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String stringCarNames = Console.readLine();

        InputValidator.IsNullOrBlank(stringCarNames);
        List<String> carNameList = InputParser.parseInput(stringCarNames);

        System.out.println("시도할 횟수는 몇 회인가요?");
        String countInput = Console.readLine();
        int iterationCount = InputValidator.parseIterationCount(countInput);
        InputValidator.upperThanLimit(carNameList, 5);

        RacingGame.start(carNameList, iterationCount);
    }
}