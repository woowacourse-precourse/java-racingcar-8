package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        // 자동차 이름 입력 받기
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분");
        String input = Console.readLine();


        // 시도 횟수 입력
        System.out.println("시도할 횟수는 몇 회인가요?");
        String inputNum = Console.readLine();

        // 자동차 이동

        // 결과 출력
        // String play = RacingGame.printResult(input);


        //우승자 출력
        // String result = RacingGame.getWinners(input);
        // System.out.println("최종 우승자 : " + result);

    }
}
