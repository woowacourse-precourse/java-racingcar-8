package racingcar;

import java.util.List;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String inputNames = Console.readLine();
        if (inputNames.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 비어 있습니다.");
        }
        System.out.println("시도할 횟수는 몇 회인가요?");
        String inputTryCount = Console.readLine();
        if (inputTryCount.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 비어 있습니다.");
        }
        System.out.println();

        List<String> winners = new StringRacingCar().runRace(inputNames, inputTryCount);

        // 최종 우승자 출력
        new RacePrinter().printWinners(winners);

    }
}
