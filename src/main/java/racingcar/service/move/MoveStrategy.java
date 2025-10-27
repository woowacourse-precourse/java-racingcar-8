package racingcar.service.move;

/*
* 자동차 이동 여부를 판단하는 전략 인터페이스
* - 실제 전진 조건은 구현체에서 정의
* */
public interface MoveStrategy {
    boolean isMovable();
}
