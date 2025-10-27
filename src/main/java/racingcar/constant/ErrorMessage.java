package racingcar.constant;

public class ErrorMessage {
    // Position 관련
    public static final String INVALID_POSITION = "[ERROR] 위치는 0 이상이어야 합니다.";
    
    // Name 관련
    public static final String EMPTY_NAME = "[ERROR] 이름은 비어있을 수 없습니다.";
    public static final String INVALID_NAME_LENGTH = "[ERROR] 이름은 1자 이상 5자 이하여야 합니다.";
    
    // Names 관련
    public static final String DUPLICATE_NAME = "[ERROR] 중복된 이름이 있습니다.";
    
    // TryCount 관련
    public static final String INVALID_TRY_COUNT_FORMAT = "[ERROR] 시도 횟수는 숫자여야 합니다.";
    public static final String INVALID_TRY_COUNT = "[ERROR] 시도 횟수는 1 이상이어야 합니다.";
    
    private ErrorMessage() {
    }
}