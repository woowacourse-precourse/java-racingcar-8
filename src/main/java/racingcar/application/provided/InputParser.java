package racingcar.application.provided;

import racingcar.domain.Race;

public interface InputParser {
    public Race parse(String carNamesInput, String tryNumberInput);
}
