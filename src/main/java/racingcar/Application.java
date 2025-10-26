package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {

    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        final String carNames = Console.readLine();

        System.out.println("시도할 횟수는 몇 회인가요?");
        final int raceReps = Integer.parseInt(Console.readLine());

        RaceController raceController = new RaceController(carNames, raceReps);

        System.out.println("실행 결과");
        raceController.race();
        raceController.printWinners();
    }
}
