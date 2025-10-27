package racingcar.domain;

import racingcar.domain.event.OneRoundFinishEvent;
import racingcar.domain.event.OneRoundFinishListener;
import racingcar.domain.number.NumberGenerator;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {

    private final RacingCars racingCars;
    private final int roundNumber;
    private final NumberGenerator numberGenerator;

    private final List<OneRoundFinishListener> listeners = new ArrayList<>();

    public RacingGame(List<String> carNames, int roundNumber, NumberGenerator numberGenerator) {
        this.racingCars = new RacingCars(carNames);
        this.roundNumber = roundNumber;
        this.numberGenerator = numberGenerator;
    }

    public void playGame() {
        for (int i = 0; i < roundNumber; i++) {
            playRound();
            OneRoundFinishEvent oneRoundFinishEvent = createEvent();
            publishEvent(oneRoundFinishEvent);
        }
    }

    public void addListener(OneRoundFinishListener listener) {
        listeners.add(listener);
    }

    public List<String> getWinnersNames() {
        return racingCars.findWinnersNames();
    }

    private void playRound() {
        racingCars.moveAll(numberGenerator);
    }

    private OneRoundFinishEvent createEvent() {
        return new OneRoundFinishEvent(racingCars.getAllCarStatusDto());
    }

    private void publishEvent(OneRoundFinishEvent oneRoundFinishEvent) {
        for (OneRoundFinishListener listener : listeners) {
            listener.onRoundFinish(oneRoundFinishEvent);
        }
    }
}
