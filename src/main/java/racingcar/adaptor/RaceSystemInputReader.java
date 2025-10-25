package racingcar.adaptor;

import camp.nextstep.edu.missionutils.Console;
import java.util.NoSuchElementException;
import racingcar.hexagon.application.RaceInitialization;
import racingcar.hexagon.domain.Name;
import racingcar.hexagon.domain.Names;
import racingcar.hexagon.domain.Rounds;
import racingcar.hexagon.outbound.RaceInitializationReader;

public class RaceSystemInputReader implements RaceInitializationReader {

    @Override
    public RaceInitialization getInit() {
        displayInstructionForNames();
        Names names = readNames();

        displayInstructionForRounds();
        Rounds rounds = readRounds();

        return new RaceInitialization(names, rounds);
    }

    private static void displayInstructionForNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    private Names readNames() {
        Names names = new Names();

        for (String part : readInputParts()) {
            names.append(new Name(part));
        }

        return names;
    }

    private String[] readInputParts() {
        final String DELIMITER = ",";
        return readLine().split(DELIMITER);
    }

    private String readLine() {
        try {
            return Console.readLine();
        } catch (NoSuchElementException e) {
            return "";
        }
    }

    private static void displayInstructionForRounds() {
        System.out.println("시도할 횟수는 몇 회인가요?");
    }

    private Rounds readRounds() {
        long number = readInputNumber();
        return Rounds.of(number);
    }

    private long readInputNumber() {
        String input = readLine();
        try {
            return Long.parseLong(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("정수만 입력 가능합니다 : " + input, e);
        }
    }
}
