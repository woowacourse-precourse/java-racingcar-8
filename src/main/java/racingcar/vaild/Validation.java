package racingcar.vaild;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Validation {

    public static void isCarName(String car) {
        if (car.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5이하만 가능합니다.");
        }
    }

    public static void isRab(int rab) {
        if (rab > 10) {
            throw new IllegalArgumentException("최대 경주 횟수는 10회입니다.");
        }
    }

    public static void isNotPlus(int rab) {
        if (rab <= 0) {
            throw new IllegalArgumentException("경기 횟수는 1회 이상이여야 합니다.");
        }
    }

    public static void isEmptyCars(String cars) {
        if (cars.isEmpty()) {
            throw new IllegalArgumentException("Null 혹은 공백 문자가 포함되었습니다.");
        }
    }

    public static void validateDuplicateCarNames(List<String> carNames) {
        Set<String> uniqueNames = new HashSet<>(carNames);
        if (uniqueNames.size() < carNames.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }
}
