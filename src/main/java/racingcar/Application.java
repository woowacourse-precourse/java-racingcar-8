package racingcar;


import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        OutPut.askCarNames();
        String inputCarNames = Console.readLine();
        List<String> carNames = Validators.parseAndValidateNames(inputCarNames);

        OutPut.askAttemptCounts();
        String inputAttempts = Console.readLine();
        int attempts = Validators.validateAttempts(inputAttempts);

        NumberPicker numberPicker = new RaceNumberPicker();
        MovementRule movementRule = new CarMovementRule(4);
        Race race = new Race(new Cars(carNames), movementRule, numberPicker);

        OutPut.printHeader();

        var rounds = race.run(attempts);
        for (var round : rounds) {
            for (var car : round) {
                OutPut.printRoundLine(car.name, car.position);
            }
            OutPut.printBlankLine();
        }

        //TODO: 우승자 출력
    }
}
