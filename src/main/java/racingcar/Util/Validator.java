package racingcar.Util;

import java.util.List;

public class Validator {
    public static void carName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 최대 5자 까지 입력 가능합니다.");
        }
    }
    public static void trialCount(String count) {
        try {
            int trialCount = Integer.parseInt(count);
            if(trialCount < 1) {
                throw new IllegalArgumentException("시도 횟수는 1회 이상 이어야 합니다.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("잘못된 이동 횟수를 입력하셨습니다.");
        }
    }
    public static void validateDuplicateName(List<String> names) {

    }
}
