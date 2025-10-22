package racingcar.application.provided;

import racingcar.domain.RacingTrack;

public interface InputParserUseCase {
    public RacingTrack parse(String carNamesInput, String tryNumberInput);
}
