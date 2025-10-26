package racingcar.model.utils;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringTokenizer;
import racingcar.exception.CarRaceError;

/**
 * '자동차 경주' 게임의 입력 값을 분석하는 utility 클래스이다.
 */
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

    /**
     * 원본 자동차 이름 문자열을 쉼표 구분자로 파싱하고,
     * 각각의 이름이 5자를 초과하지 않으면,
     * { 자동차 이름 : 초기 점수(빈 문자열) }의 Key-Value 형태로,
     * Map에 저장되어 반환한다.
     *
     * @param rawCarNames 원본 자동차 이름 문자열
     * @return { 자동차 이름 : 초기 점수 }
     */
    public static Map<String, String> preprocessInput(final String rawCarNames) {
        if (!hasDelimiterForParsing(rawCarNames)) {
            throw new IllegalArgumentException(CarRaceError.EMPTY_DELIMITER_FOR_PARSING);
        }

        // 원본 자동차 이름을 쉼표 구분자로 파싱한다.
        StringTokenizer stringTokenizer = new StringTokenizer(rawCarNames, DELIMITER_FOR_PARSING);

        // 전처리된 결과물을 저장할 객체를 선언한다.
        Map<String, String> preprocessedResult = new LinkedHashMap<>();

        while(stringTokenizer.hasMoreTokens()) {
            String carName = stringTokenizer.nextToken();

            if (isLengthExceedingFive(carName)) {
                throw new IllegalArgumentException(CarRaceError.LENGTH_EXCEEDING_FIVE);
            }

            // 5자를 초과하지 않으므로 { carName : INITIAL_SCORE }를 추가한다.
            preprocessedResult.put(carName, INITIAL_SCORE);
        }

        return preprocessedResult;
    }
}
