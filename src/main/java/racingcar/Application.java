package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        var inputParser= new InputParser();

        String carNameInput = Console.readLine();
        List<String> x = inputParser.parseCarName(carNameInput);
        int roundCount = Integer.parseInt(Console.readLine());

        var game = new Game(x);

        for (int i = 0; i < roundCount; i ++){
            game.simulateSingleRound();
        }
        Console.close();
    }
}
