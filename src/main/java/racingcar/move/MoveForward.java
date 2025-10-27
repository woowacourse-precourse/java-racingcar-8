package racingcar.move;

public class MoveForward implements Move {
    private static final int CAN_MOVE_STANDARD = 4;
    private static final int CAN_MOVE_NUM = 1;
    private static final int CANNOT_MOVE_NUM = 0;

    @Override
    public int move() {
        int randomNum = randomNumToGo();

        if (randomNum >= CAN_MOVE_STANDARD) {
            return CAN_MOVE_NUM;
        }
        return CANNOT_MOVE_NUM;
    }
}
