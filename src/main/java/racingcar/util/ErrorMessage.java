package racingcar.util;

public final class ErrorMessage {
    private ErrorMessage() { }

    // 공통
    public static final String INPUT_REQUIRED = "입력을 확인하세요.";

    // 이름 관련
    public static final String NAME_NULL = "이름이 null입니다.";
    public static final String NAME_EMPTY = "빈 이름은 허용되지 않습니다.";
    public static final String NAME_LENGTH = "자동차 이름은 1~5자여야 합니다.";
    public static final String NAME_SEPARATOR = "이름 구분자는 쉼표(,)만 사용할 수 있습니다.";

    // 시도 횟수 관련
    public static final String ROUNDS_NULL = "시도 횟수 입력이 null입니다.";
    public static final String ROUNDS_EMPTY = "시도 횟수를 입력하세요.";
    public static final String ROUNDS_FORMAT = "시도 횟수는 정수여야 합니다.";
    public static final String ROUNDS_RANGE = "시도 횟수는 1 이상이어야 합니다.";
    public static final String ROUNDS_PARSE_FAIL = "시도 횟수 파싱에 실패했습니다.";
}

