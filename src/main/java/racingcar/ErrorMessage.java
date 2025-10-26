package racingcar;

public final class ErrorMessage {
    private ErrorMessage() {};

    public static final String NAME_TOO_LONG = "자동차 이름이 5글자를 초과하였습니다";
    public static final String COMMA_IN_WRONG_PLACE= "입력값이 `,`으로 시작하거나 끝납니다";
    public static final String NAME_IS_BLANK= "빈 칸을 이름으로 활용할 수 없습니다!";
    public static final String COMMAS_IN_A_ROW = "두 개 이상의 `,`이 연속으로 나열되어 있습니다.";
}
