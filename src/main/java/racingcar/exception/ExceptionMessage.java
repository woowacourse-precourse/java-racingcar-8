package racingcar.exception;

public abstract class ExceptionMessage {

    // domain
    public static final String INVALID_CAR_NAME = "자동차 이름은 1자 이상 5자 이하이어야 합니다: ";
    public static final String INVALID_ROUND_COUNT = "반복 횟수는 1 이상이어야 합니다.";
    public static final String CAR_NAME_LIST_CANNOT_BE_EMPTY = "자동차 이름 목록은 비어 있을 수 없습니다.";
    public static final String NUMBER_GENERATOR_CANNOT_BE_NULL = "NumberGenerator는 null일 수 없습니다.";
    public static final String MOVE_POLICY_CANNOT_BE_NULL = "MovePolicy는 null일 수 없습니다.";

    // io
    public static final String INPUT_NAME_IS_EMPTY = "이름이 입력되지 않았습니다.";
    public static final String INPUT_TRIES_IS_EMPTY = "시도 횟수가 입력되지 않았습니다.";
    public static final String INPUT_ROUND_COUNT_IS_INVALID = "시도 횟수는 숫자여야 합니다.";
    public static final String TRY_COUNT_FORMAT = "시도 횟수는 %d회 이상이어야 합니다.";

    private ExceptionMessage() {
    }
}
