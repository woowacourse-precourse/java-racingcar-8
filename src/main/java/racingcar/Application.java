package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        var inputParser= new InputParser();

        String carNameInput = Console.readLine();
        List<String> x = inputParser.parseCarName(carNameInput);
        int roundCount = Integer.parseInt(Console.readLine());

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
