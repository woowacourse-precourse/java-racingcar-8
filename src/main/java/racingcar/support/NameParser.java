package racingcar.support;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

// 자동차 이름 문자열을 쉼표 기준으로 파싱
public class NameParser {
    public List<String> parse(String input) {
        if(input == null) {
            throw new IllegalArgumentException("자동차의 이름을 입력해주세요.");
        }

        String[] tokens = input.split(",");
        List<String> names = new ArrayList<>();

        for(String token : tokens) {
            String name = token.trim();

            if(name.isEmpty()) {
                throw new IllegalArgumentException("빈 이름은 허용되지 않습니다.");
            }

            if(name.length() < 1 || name.length() > 5) {
                throw new IllegalArgumentException("자동차의 이름은 5자 이하여야 합니다.");
            }

            names.add(name);
        }

        checkDuplicateNames(names);

        if(names.size() < 2) {
            throw new IllegalArgumentException("자동차는 최소 2대 이상이어야 합니다.");
        }

        return names;
    }

    private void checkDuplicateNames(List<String> names) {
        HashSet<String> existingNames = new HashSet<>();

        for(String name : names) {
            if(!existingNames.isEmpty() && existingNames.contains(name)) {
                throw new IllegalArgumentException("자동차 이름이 중복됩니다: " + name);
            }

            existingNames.add(name);
        }
    }
}
