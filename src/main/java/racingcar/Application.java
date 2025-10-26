package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        String carNameInput = Console.readLine();
        var test= new InputParser();
        List<String> x = test.parseCarName(carNameInput);
        for (var s: x) System.out.println(s);

        Console.close();
    }
}
