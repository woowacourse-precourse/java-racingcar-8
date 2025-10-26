package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        String carNameInput = Console.readLine();
        var test= new InputParser();
        List<String> x = test.parseCarName(carNameInput);

        var game = new Game(x);

        int roundCount= Integer.parseInt(Console.readLine());
        for (int i = 0; i < roundCount; i ++){
//            game.simulateSingleRound();
        }
        Console.close();
    }
}
