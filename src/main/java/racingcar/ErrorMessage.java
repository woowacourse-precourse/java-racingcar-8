package racingcar;

public final class ErrorMessage {
    private ErrorMessage() {};

    // parseCarName 에러 메세지
    public static final String NAME_TOO_LONG = "자동차 이름이 5글자를 초과하였습니다";
    public static final String COMMA_IN_WRONG_PLACE= "입력값이 `,`으로 시작하거나 끝납니다";
    public static final String NAME_IS_BLANK= "빈 칸을 이름으로 활용할 수 없습니다!";
    public static final String COMMAS_IN_A_ROW = "두 개 이상의 `,`이 연속으로 나열되어 있습니다.";
    public static final String DUPLICATE_NAME= "중복되는 이름이 있습니다.";

    // parseRoundCount 에러 메세지
    public static final String ROUND_COUNT_INPUT_NOT_INTEGER = "시도할 횟수로 정수를 입력해주세요";
    public static final String ROUND_COUNT_NOT_POSITIVE = "시도할 횟수는 양수인 정수만 가능합니다!";
}
