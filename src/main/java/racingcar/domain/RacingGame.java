package racingcar.domain;

import java.util.List;

public class RacingGame {
    private final Cars cars;
    private final int attempts;
    private final List<List<Integer>> predefinedNumbers; // 테스트용 랜덤 값 주입

    // 실제 게임용 생성자
    public RacingGame(Cars cars, int attempts) {
        this(cars, attempts, null);
    }

    // 테스트용 생성자
    public RacingGame(Cars cars, int attempts, List<List<Integer>> predefinedNumbers) {
        if (attempts < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
        this.cars = cars;
        this.attempts = attempts;
        this.predefinedNumbers = predefinedNumbers;
    }

    public List<String> play() {
        for (int i = 0; i < attempts; i++) {
            moveRound(i);
        }
        return cars.getWinners();
    }

    private void moveRound(int round) {
        List<Integer> numbers;
        if (predefinedNumbers != null) {
            numbers = predefinedNumbers.get(round);
        } else {
            numbers = cars.getCars().stream()
                    .map(car -> camp.nextstep.edu.missionutils.Randoms.pickNumberInRange(0, 9))
                    .toList();
        }
        cars.moveAll(numbers);
    }

    public Cars getCars() {
        return cars;
    }
}
