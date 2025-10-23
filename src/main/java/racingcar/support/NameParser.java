package racingcar.support;

import java.util.ArrayList;
import java.util.List;

// 자동차 이름 문자열을 쉼표 기준으로 파싱
public class NameParser {
    public List<String> parse(String input) {
        String[] tokens = input.split(",");
        List<String> names = new ArrayList<>();

        for(String token : tokens) {
            String name = token.trim();
            names.add(name);
        }

        return names;
    }
}
