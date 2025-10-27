package racingcar.domain;

import racingcar.util.RandomNumberGenerator;

import java.util.List;

public class RacingGame {
    private final Cars cars;
    private final int roundCount;
    private final RandomNumberGenerator randomNumberGenerator;

    public RacingGame(List<String> carNames, int roundCount, RandomNumberGenerator randomNumberGenerator) {
        validateRoundCount(roundCount);
        this.cars = new Cars(carNames);
        this.roundCount = roundCount;
        this.randomNumberGenerator = randomNumberGenerator;
    }

    private void validateRoundCount(int roundCount) {
        if (roundCount <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }

    public void playRound() {
        List<Integer> randomValues = generateRandomValues();
        cars.moveAll(randomValues);
    }

    private List<Integer> generateRandomValues() {
        return randomNumberGenerator.generateRandomValues(cars.getCars().size());
    }

    public int getRoundCount() {
        return roundCount;
    }

    public Cars getCars() {
        return cars;
    }

    public List<String> getWinners() {
        return cars.getWinners();
    }
}