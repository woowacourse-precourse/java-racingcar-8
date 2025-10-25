package racingcar.support;

import java.util.*;

public class NameParser {
    private static final int MAX_NAME_LENGTH = 5;

    public static List<String> parse(String rawNames) {
        if(rawNames == null || rawNames.isBlank()) {
            throw new IllegalArgumentException("자동차 이름이 비어있습니다.");
        }
        //쉼표로 나누고 앞뒤 공백 제거
        String[] tokens = rawNames.split(",");
        List<String> names = new ArrayList<>();

        for (String token : tokens){
            String name = token.trim();

            // 1) 빈 문자열 금지
            if (name.isEmpty()) {
                throw new IllegalArgumentException("빈 이름은 입력할 수 없습니다.");
            }
            //2) 이름길이 제한
            if (name.length() > MAX_NAME_LENGTH) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
            }
            //3) 중복 이름 금지
            if(names.contains(name)){
                throw new IllegalArgumentException("중복된 자동차 이름이 있습니다." + name);

            }
            names.add(name);


        }
        return names;
    }
}
