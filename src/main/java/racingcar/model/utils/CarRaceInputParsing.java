package racingcar.model.utils;

public abstract class CarRaceInputParsing {
    private static final String DELIMITER_FOR_PARSING = ",";
    private static final String INITIAL_SCORE = "";
    private static final int LENGTH_OF_FIVE = 5;

    /**
     * 자동차 이름이 5자를 초과하는 지를 검사한다.
     * @param carName 자동차 이름
     * @return 5자를 초과하면 true, 그렇지 않으면 false 반환
     */
    public static boolean isLengthExceedingFive(final String carName) {
        return carName.length() > LENGTH_OF_FIVE;
    }

    /**
     * 입력 문자열이 Parsing에 사용할 구분자를 가지고 있는지 검사한다.
     * @param rawCarNames 입력 문자열
     * @return 존재하면 true, 그렇지 않으면 false
     */
    public static boolean hasDelimiterForParsing(String rawCarNames) {
        return rawCarNames.contains(DELIMITER_FOR_PARSING);
    }
}
