package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        var inputParser= new InputParser();


        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carNameInput = Console.readLine();
        List<String> x = inputParser.parseCarName(carNameInput);

        System.out.println("시도할 횟수는 몇 회인가요?");
        int roundCount = inputParser.parseRoundCount(Console.readLine());

        var game = new Game(x, new RandomNumberGeneratorImpl());
        System.out.println("실행 결과");
        for (int i = 0; i < roundCount; i ++){
            game.simulateSingleRound();
            game.printGameStatus();
            System.out.println();
        }

        System.out.println(game.getWinnerString());
        Console.close();
    }
}
