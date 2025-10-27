package racingcar;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CarNameManager {
    public static List<String> parse(String input){

        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("빈 문자열입니다.");
        }

        List<String> names = Arrays.stream(input.split(","))
                .map(String::trim)
                .collect(Collectors.toList());

        if (names.stream().allMatch(String::isEmpty)) {
            throw new IllegalArgumentException("쉼표(,)만 입력되었습니다.");
        }

        if (names.stream().anyMatch(String::isEmpty)) {
            throw new IllegalArgumentException("비어있는 이름이 있습니다.");
        }

        if(names.size() > 100){
            throw new IllegalArgumentException("100개 이상의 이름이 입력되었습니다.");
        }

        checkDuplicates(names);
        for(String name : names){
            CarNameValidator.validate(name);
        }

        return names;
    }

    private static void checkDuplicates(List<String> names){
        long uniqueCount = names.stream().distinct().count();
        if (uniqueCount != names.size()) {
            throw new IllegalArgumentException("중복된 이름이 있습니다.");
        }
    }
}
