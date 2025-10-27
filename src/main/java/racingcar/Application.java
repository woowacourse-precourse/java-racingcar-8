package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        var inputParser= new InputParser();

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        List<String> parsedCarNameList = inputParser.parseCarName(Console.readLine());

        System.out.println("시도할 횟수는 몇 회인가요?");
        int parsedRoundCount = inputParser.parseRoundCount(Console.readLine());

        // 게임 생성
        var game = new Game(parsedCarNameList, new RandomNumberGeneratorImpl());

        System.out.println("실행 결과");
        // 시뮬레이션 한 번 --> 현환 출력 한 번 을 parsedRoundCount 만큼 반복
        for (int i = 0; i < parsedRoundCount; i ++){
            game.simulateSingleRound();
            game.printGameStatus();

            System.out.println(); // 각 실행마다의 상태 출력을 구분하기 위해 빈줄 출력
        }

        System.out.println(game.getWinnerString());
        Console.close();
    }
}
