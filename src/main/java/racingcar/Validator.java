package racingcar;

import java.util.Arrays;
import java.util.List;

public class Validator {
    private static final int MAX_NAME_LENGTH = 5;

    /**
     * 자동차 이름들의 유효성을 검증한다.
     * 각 이름은 비어있지 않고 5자 이하여야 한다.
     *
     * @param input 쉼표로 구분된 자동차 이름 문자열
     */
    public void validateCarNames(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException();
        }

        List<String> names = Arrays.asList(input.split(","));
        validateEachName(names);
    }

    /**
     * 각 자동차 이름이 비어있지 않고 5자 이하인지 검증한다.
     *
     * @param names 검증할 자동차 이름 목록
     */
    private void validateEachName(List<String> names) {
        for (String name : names) {
            String trimmedName = name.trim();
            if (trimmedName.isEmpty()) {
                throw new IllegalArgumentException();
            }
            if (trimmedName.length() > MAX_NAME_LENGTH) {
                throw new IllegalArgumentException();
            }
        }
    }

    /**
     * 시도 횟수가 양수인지 검증한다.
     *
     * @param input 검증할 시도 횟수 문자열
     * @return 검증된 시도 횟수
     */
    public int validateRoundCount(String input) {
        try {
            int count = Integer.parseInt(input.trim());
            if (count <= 0) {
                throw new IllegalArgumentException();
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }
}