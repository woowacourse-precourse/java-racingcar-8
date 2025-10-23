package racingcar;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;


public class Application {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String stringCarNames = sc.nextLine();

        InputHandler.IsNullOrBlank(stringCarNames);
        List<String> carNameList = InputHandler.parseInput(stringCarNames);

        System.out.println("시도할 횟수는 몇 회인가요?");
        String countInput = sc.nextLine();
        int iterationCount = InputHandler.parseIterationCount(countInput);
        InputHandler.upperThanLimit(carNameList, 5);

        racingGame.start(carNameList,iterationCount);
    }
}
