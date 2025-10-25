package racingcar.domain;

import java.util.List;

public class RacingGameService {
    public void createGame(String namesInput, int count) {
        List<String> names = NameParser.parseNames(namesInput);
    }
}
