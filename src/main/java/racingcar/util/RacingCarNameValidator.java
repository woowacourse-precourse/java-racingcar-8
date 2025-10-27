package racingcar.util;

import java.util.List;

/**
 * 자동차 이름 검증용 유틸리티 클래스
 */
public class RacingCarNameValidator {

    // 이름의 최대 길이
    private static final int MAX_LEN = 5;

    private static final String NO_NAME_MASSAGE = "이름이 비어있습니다.";
    private static final String OVER_LEN_NAME_MASSAGE = "이름은 " + MAX_LEN + "자 이하만 가능합니다.";
    private static final String DUPLICATED_NAME_MASSAGE = "중복된 이름이 존재합니다.";

    /**
     * 객체 생성 및 상속 방지
     */
    private RacingCarNameValidator() {
        throw new AssertionError();
    }

    /**
     * List로 주어진 이름에 대한 검증 수행
     *
     * @param names
     */
    public static void validate(List<String> names) {
        if (names.stream().anyMatch(name -> name == null || name.isBlank())) {
            throw new IllegalArgumentException(NO_NAME_MASSAGE);
        }

        if (names.stream().anyMatch(name -> name.length() > MAX_LEN)) {
            throw new IllegalArgumentException(OVER_LEN_NAME_MASSAGE);
        }

        if (names.stream().distinct().count() != names.size()) {
            throw new IllegalArgumentException(DUPLICATED_NAME_MASSAGE);
        }
    }
}
