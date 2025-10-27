package racingcar;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ValidateNames {
    public List<String> parse(String names) {
        // 추가적인 고민
        // 1. 이름에 공백이 있는 경우 공백도 하나의 글자로 볼 경우 (하나의 글자로 보고 있다.)
        // 2. 이름에 대소문자로 이루어져 있는 경우 (대소문자를 구분하고 있다.)
        if (names == null) {
            throw new IllegalArgumentException("시도 횟수 입력이 null 입니다.");
        }
        String s = names.trim();
        if (s.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 비어 있습니다.");
        }

        if (s.endsWith(",")) {
            throw new IllegalArgumentException("마지막에 쉼표(,)가 올 수 없습니다.");
        }

        String[] tokens = s.split(","); // 마지막 ,다음은 버려진다.
        // String[] tokens = s.split(",", -1); // 마지막 , 다음에 ''로 구분해서 예외처리가 발생된다.
        List<String> result = new ArrayList<>(tokens.length);
        Set<String> dupCheck = new HashSet<>(); // 중복 방지

        for (String token : tokens) {
            String name = token.trim();

            if (name.isEmpty()) {
                throw new IllegalArgumentException("자동차 이름에 공백만 있는 항목이 있습니다.");
            }
            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
            }
            if (!dupCheck.add(name)) {
                throw new IllegalArgumentException("자동차 이름이 중복되었습니다: " + name);
            }
            result.add(name);
        }
        return result;
    }
}
