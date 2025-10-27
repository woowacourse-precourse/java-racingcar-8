package racingcar.model.vo;

public record Attempt(int attemptNumber) {
    public Attempt {
        if (attemptNumber <= 0) {
            throw new IllegalArgumentException("실행 횟수는 1이상의 양수를 입력해야 합니다");
        }
    }
}
