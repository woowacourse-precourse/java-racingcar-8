package racingcar;


import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.rule.CarMovementRule;
import racingcar.domain.Cars;
import racingcar.domain.rule.MovementRule;
import racingcar.infra.RaceNumberPicker;
import racingcar.port.NumberPicker;
import racingcar.service.Race;
import racingcar.support.Validators;
import racingcar.ui.OutPut;

import java.util.List;
import java.util.StringJoiner;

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

        List<String> winners = race.getWinners();
        OutPut.printWinners(sumWinnersName(winners));
    }

    public static String sumWinnersName(List<String> names) {
        StringJoiner joiner = new StringJoiner(", ");
        names.forEach(joiner::add);
        return joiner.toString();
    }
}
