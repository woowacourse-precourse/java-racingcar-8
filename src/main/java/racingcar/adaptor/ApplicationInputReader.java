package racingcar.adaptor;

import camp.nextstep.edu.missionutils.Console;
import java.util.NoSuchElementException;
import racingcar.hexagon.application.RaceInitialization;
import racingcar.hexagon.domain.Name;
import racingcar.hexagon.domain.Names;
import racingcar.hexagon.domain.Turn;
import racingcar.hexagon.outbound.RaceInitializationProvider;

public class ApplicationInputReader implements RaceInitializationProvider {

    private static final String INPUT_CAR_NAMES = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String INPUT_TURN = "시도할 횟수는 몇 회인가요?";
    private static final String DELIMITER = ",";

    @Override
    public RaceInitialization getInit() {
        System.out.println(INPUT_CAR_NAMES);
        Names names = readNames();

        System.out.println(INPUT_TURN);
        Turn turn = readTurn();

        return new RaceInitialization(names, turn);
    }

    private Names readNames() {
        Names names = new Names();

        for (String part : readInputParts()) {
            Name name = new Name(part);
            names = names.add(name);
        }

        return names;
    }

    private String[] readInputParts() {
        return readLine().split(DELIMITER);
    }

    private Turn readTurn() {
        long number = readInputNumber();
        return new Turn(number);
    }

    private long readInputNumber() {
        String input = readLine();
        try {
            return Long.parseLong(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("정수만 입력 가능합니다", e);
        }
    }

    private String readLine() {
        try {
            return Console.readLine();
        } catch (NoSuchElementException e) {
            return "";
        }
    }
}
