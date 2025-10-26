package racingcar.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 자동차 입력에 대한 검증
 */
public class InputCarNamesVerification {
    public static void inputCarsNameAllVerification(List<String> input) {
        notInputValidate(input);
        inputValidateNotEmpty(input);
        inputValidateOverlap(input);
        inputValidateMaxName(input);
    }

    private static void notInputValidate(List<String> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("자동차를 입력하지 않았습니다.");
        }
    }

    private static void inputValidateNotEmpty(List<String> list) {
        if (list.stream().anyMatch(String::isBlank)) {
            throw new IllegalArgumentException("이름이 없는 자동차가 있습니다.");
        }
    }

    private static void inputValidateOverlap(List<String> list) {
        Set<String> reserveList = new HashSet<>(list);
        if (reserveList.size() != list.size()) {
            throw new IllegalArgumentException("중복된 자동차 이름이 있습니다.");
        }
    }

    private static void inputValidateMaxName(List<String> list) {
        for (String name : list) {
            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차의 이름은 5글자 이상입니다.");
            }
        }
    }

// 횟수 입력 시 양수인 정수가 아닌 문자, 음수, 0이 들어갔을 때
// 횟수를 입력하지 않았을 때
}