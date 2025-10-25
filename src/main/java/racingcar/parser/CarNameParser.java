package racingcar.parser;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CarNameParser {
    private static final String DELIMITER = ","; // 구분자

    public List<String> parse(String input){
        // 최소한의 검증만 수행
        if(input==null || input.trim().isEmpty()){
            throw new IllegalArgumentException("입력값이 없습니다.");
        }

        String[] parseInput = input.split(DELIMITER);

        return Arrays.stream(parseInput)
                .map(String::trim)
                .collect(Collectors.toList());
    }

}
