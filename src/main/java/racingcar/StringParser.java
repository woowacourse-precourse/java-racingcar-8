package racingcar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
1. 콤마를 기준으로 파싱한다
2. 글자가 5를 넘는 경우 IllegalArgumentException을 발생시킨다
 */

public class StringParser {

    ArrayList<String> parseCars(String input) {
        List<String> cars =
                Arrays.stream(input.split(","))
                        .map(String::trim)
                        .toList();


        for (String car : cars) {
            if (car.length() > 5) {
                throw new IllegalArgumentException("자동차의 이름은 5이하만 가능합니다");
            }
        }

        return new ArrayList<>(cars);

    }
}
