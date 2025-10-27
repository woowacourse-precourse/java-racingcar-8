package racingcar.service;

import java.util.List;

public interface RacingGameService {
    List<String> parseNames(String rawNames);
    int parseAttempts(String rawAttempts);
}
