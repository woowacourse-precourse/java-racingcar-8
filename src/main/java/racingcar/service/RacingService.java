package racingcar.service;

import java.util.List;
import racingcar.common.exception.ErrorMessage;
import racingcar.common.policy.MovePolicy;
import racingcar.model.Car;
import racingcar.model.CarName;
import racingcar.model.Participants;
import racingcar.model.Race;
import racingcar.snapshot.CurrentRaceStatus;
import racingcar.snapshot.WinnerList;
import racingcar.util.NameParser;
import racingcar.util.NumberParser;

public class RacingService {

    public Race createRace(String rawNames, String rawRounds) {
        final List<String> names = parseNames(rawNames);
        final int rounds = NumberParser.parsePositiveInt(rawRounds);
        final Participants participants = toParticipants(names);
        return Race.of(participants, rounds);
    }

    private List<String> parseNames(String rawNames) {
        validateRawNames(rawNames);
        final List<String> names = NameParser.parseCommaSeparated(rawNames);
        validateParsedNames(names);
        return names;
    }

    private void validateRawNames(final String rawNames) {
        if (isEmptyInput(rawNames)) {
            throw new IllegalArgumentException(ErrorMessage.NAME_LIST_EMPTY.getMessage());
        }
    }

    private boolean isEmptyInput(final String value) {
        return value == null || value.isBlank();
    }

    private void validateParsedNames(final List<String> names) {
        if (names.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.NAME_LIST_EMPTY.getMessage());
        }
    }

    private Participants toParticipants(final List<String> names) {
        final var cars = names.stream()
                .map(CarName::new)
                .map(Car::new)
                .toList();
        return new Participants(cars);
    }

    public boolean hasNextRound(Race race) {
        return race.hasNextRound();
    }

    public void proceedOneRound(Race race, MovePolicy policy) {
        race.proceedOneRound(policy);
    }

    public CurrentRaceStatus getCurrentRaceStatus(Race race) {
        return race.getRaceStatus();
    }

    public WinnerList getWinners(Race race) {
        return new WinnerList(race.winners());
    }
}
