package racingcar.strategy;

// 자동차 이동 전략을 정의하는 인터페이스 (전략 패턴)
public interface MoveStrategy {
    // 난수를 생성하여 반환
    int generateRandomNumber();

    // 주어진 값으로 전진 여부를 결정 (기본: 4 이상일 때 전진)
    default boolean shouldMove(int randomValue) {
        return randomValue >= 4;
    }
}

