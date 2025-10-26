package racingcar.util;

public class ExceptionMessage {
    public static final String EMPTY_NAME_NOT_ALLOWED = "빈 입력 또는 공백으로 된 이름은 사용할 수 없습니다.";
    public static final String INVALID_NAME_FORMAT = "자동차 이름에는 영문자, 완성형 한글, 숫자만 사용 가능합니다.";
    public static final String INVALID_NUMBER_OF_ATTEMPTS = "시도할 횟수는 10 이하의 자연수만 입력 가능합니다.";
    public static final String INVALID_QUANTITY_OF_NAMES = "경주할 자동차를 2대 이상 입력해주세요.(최대 10대)";
    public static final String NAME_LENGTH_EXCEEDED = "자동차 이름은 5자 이하로만 지정할 수 있습니다.";
    public static final String OVERLAP_NAME_NOT_ALLOWED = "자동차 이름은 중복되게 입력할 수 없습니다.";

    private ExceptionMessage() {
    }
}
