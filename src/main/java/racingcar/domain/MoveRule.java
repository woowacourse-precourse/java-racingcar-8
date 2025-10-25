package racingcar.domain;

public class MoveRule {

    // 요구사항: 0~9 중 4 이상이면 전진
    public boolean canMove(int number) {
        return number >= 4;
    }
}
