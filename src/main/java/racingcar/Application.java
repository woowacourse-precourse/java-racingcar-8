package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        // 자동차 이름 입력 받기
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();


        // 시도 횟수 입력
        System.out.println("시도할 횟수는 몇 회인가요?");
        int tryCount = Integer.parseInt(Console.readLine());

        // 결과 출력
        System.out.println("실행결과");

        RacingGame game = new RacingGame(input);
        game.startRace(tryCount);
        game.printWinners();

        Console.close();
    }
}
