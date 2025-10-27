package racingcar.car;

public class CarConstants {
    public static final String CAR_NAME_DELIMITER = ",";
    public static final int CAR_MAX_LENGTH = 5;
    private static final String ENGLISH_REGEXP = "a-zA-Z";
    private static final String KOREAN_REGEXP = "ㄱ-ㅎ가-힣";
    public static final String CAR_NAME_FORMAT_REGEXP =
            "^[" + KOREAN_REGEXP + ENGLISH_REGEXP + CAR_NAME_DELIMITER + "]+$";
}
