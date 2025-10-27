package racingcar.controller;

import racingcar.view.InputView;
import racingcar.domain.Car;
import racingcar.domain.RacingGame;

public class RacingCarController {
    private final InputView inputView;

    public RacingCarController() {
        this.inputView = new InputView();
    }

    public void run() {
        // 자동차 이름 입력 받기
        String carNamesInput = inputView.readCarNames();
        // 시도할 횟수 입력 받기
        String attemptCountInput = inputView.readAttemptCount();
    }

    private Car validateCarNameAndCreate(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해주세요.");
        } else if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
        return new Car(name);
    }

    private int validateAttemptCount() {
        String attemptCountInput = inputView.readAttemptCount();
        try {
            int count = Integer.parseInt(attemptCountInput);
            if (count < 1) {
                throw new IllegalArgumentException("시도 횟수는 1 이상의 양수여야 합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}