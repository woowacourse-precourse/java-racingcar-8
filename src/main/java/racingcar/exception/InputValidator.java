package racingcar.exception;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class InputValidator {
    public void validateCarNames(String carNames) {
        isIncludeBlankInCarName(carNames);
        isUseOtherDelimiter(carNames);
    }

    public void validateCarName(List<String> carNames) {
        Set<String> seen = new HashSet<>();

        for (String name : carNames) {
            isEmptyCarName(name);
            isOverFiveLength(name);
            checkDuplicate(seen, name);
        }
    }

    public void validateTryCount(String tryCount) {
        isNumericTryCount(tryCount);
        isOverZeroTryCount(tryCount);
    }

    // 자동차 이름에 공백이 포함되어 있는지 검사
    private void isIncludeBlankInCarName(String name) {
        if (name.contains(" ")) {
            throw new IllegalArgumentException("자동차 이름에 공백이 포함될 수 없습니다.");
        }
    }

    // 쉼표 이외의 다른 구분자 사용 여부 검사 (; : | / \ 등)
    private void isUseOtherDelimiter(String carNames) {
        if (carNames.matches(".*[;:|/\\\\!?.\\-].*")) {
            throw new IllegalArgumentException("자동차 이름은 쉼표(,)로 구분되어야 합니다. 다른 구분자를 사용하지 마세요.");
        }
    }

    // 빈 문자열 검사
    private void isEmptyCarName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 빈 문자열일 수 없습니다.");
        }
    }

    // 5자 초과 검사
    private void isOverFiveLength(String name) {
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자를 초과할 수 없습니다.");
        }
    }

    // 중복 검사 분리
    private void checkDuplicate(Set<String> seen, String name) {
        if (!seen.add(name)) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }

    // 시도 횟수가 숫자인지 검사
    private void isNumericTryCount(String tryCount) {
        if (!tryCount.matches("\\d+")) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }

    // 시도 횟수가 0 이상인지 검사
    private void isOverZeroTryCount(String tryCount) {
        if (Integer.parseInt(tryCount) < 0) {
            throw new IllegalArgumentException("시도 횟수는 0회 이상이어야 합니다.");
        }
    }
}
