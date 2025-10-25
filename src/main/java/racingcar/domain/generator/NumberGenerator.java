package racingcar.domain.generator;

/**
 * 난수 공급 포트.
 * 구현은 0 이상 9 이하의 정수를 반환해야 한다.
 * (MoveRule은 이 숫자를 사용해 이동 여부를 판정한다.)
 */
public interface NumberGenerator {
    int next();
}