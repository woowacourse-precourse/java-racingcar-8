package racingcar.validator;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class InputValidator {
    public static void validateInput(String input) {
        // 이름 분리
        String[] names = input.split(",");

        // 공백 확인
        for(String name : names){
            if(name.isEmpty()){
                throw new IllegalArgumentException("자동차 이름이 비어 있습니다.");
            }
        }

        // 중복 체크
        Set<String> carSet = new HashSet<>(Arrays.asList(names));
        if(carSet.size() != names.length){
            throw new IllegalArgumentException("중복된 자동차 이름이 있습니다.");
        }
    }

    public static void validateTryCount(String input) {
        if(input.isEmpty()){
            throw new IllegalArgumentException("시도 횟수가 입력되지 않았습니다.");
        }

        try {
            int tryCount = Integer.parseInt(input.trim());

            if(tryCount < 1){
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("입력값이 숫자가 아닙니다.");
        }
    }
}
