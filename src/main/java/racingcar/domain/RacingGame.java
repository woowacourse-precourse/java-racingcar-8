package racingcar.domain;

import java.util.List;

public class RacingGame {
    private final Cars cars;
    private final int totalAttempts;
    private int currentRound = 0; // 현재 라운드 카운트
    private final List<List<Integer>> predefinedNumbers; // 테스트용

    // 실제 게임용 생성자
    public RacingGame(Cars cars, int attempts) {
        if (attempts < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
        this.cars = cars;
        this.totalAttempts = attempts;
        this.predefinedNumbers = null;
    }

    // 테스트용 생성자 추가
    public RacingGame(Cars cars, int attempts, List<List<Integer>> predefinedNumbers) {
        if (attempts < 1) throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        this.cars = cars;
        this.totalAttempts = attempts;
        this.predefinedNumbers = predefinedNumbers;
    }

    // 한 라운드만 진행
    public void playRound() {
        if (currentRound >= totalAttempts) {
            throw new IllegalStateException("모든 라운드가 이미 진행되었습니다.");
        }

        List<Integer> numbers = cars.getCars().stream()
                .map(car -> camp.nextstep.edu.missionutils.Randoms.pickNumberInRange(0, 9))
                .toList();

        cars.moveAll(numbers);
        currentRound++;
    }

    // 전체 우승자 반환
    public List<String> getWinners() {
        return cars.getWinners();
    }

    public Cars getCars() {
        return cars;
    }

    // 테스트용 play() 메서드 (모든 라운드 진행)
    public List<String> play() {
        for (int i = 0; i < totalAttempts; i++) {
            playRound();
        }
        return getWinners();
    }
}

