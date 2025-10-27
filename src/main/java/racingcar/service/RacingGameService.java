package racingcar.service;

import racingcar.domain.Cars;
import racingcar.domain.MovePolicy;
import racingcar.domain.RandomNumberSupplier;

import java.util.List;

public interface RacingGameService {
    List<String> parseNames(String rawNames);
    int parseAttempts(String rawAttempts);
    Cars prepareCars(List<String> names);
    void runRounds(Cars cars, int attempts, RandomNumberSupplier supplier, MovePolicy policy);
    List<String> determineWinners(Cars cars);
}
