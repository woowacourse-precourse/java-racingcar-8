package racingcar;

import java.util.*;
import java.util.stream.Collectors;

final class InputValidator {
    private InputValidator() {}

    static List<String> parseNames(String line) {
        if (line == null) line = "";
        return Arrays.stream(line.split(",", -1))
                .map(String::trim)
                .toList();
    }

    static void validateNames(List<String> names) {
        if (names.isEmpty()) {
            throw new IllegalArgumentException("자동차가 최소 1개 이상이어야 합니다.");
        }
        for (String name : names) {
            if (name.isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
            }
            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 1-5자여야 합니다: " + name);
            }
        }
        Set<String> set = new HashSet<>(names);
        if (set.size() != names.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }

    static int validateRounds(String num){
        if (num == null || num.trim().isEmpty()) {
            throw new IllegalArgumentException("시도 횟수는 비어 있을 수 없습니다.");
        }
        final String s = num.trim();
        final int n;
        try{
            n = Integer.parseInt(s);
        }catch (NumberFormatException e){
            throw new IllegalArgumentException("시도 횟수는 정수 형태여야 합니다.");
        }
        if (n < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        }
        return n;
    }
}
