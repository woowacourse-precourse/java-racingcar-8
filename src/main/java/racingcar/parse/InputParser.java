package racingcar.parse;

import static camp.nextstep.edu.missionutils.Console.readLine;

import racingcar.domain.Cars;

import java.util.*;
import java.util.stream.Collectors;

public class InputParser {
    public Cars parseCars() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String raw = readLine();
        String src = raw == null ? "" : raw;
        List<String> tokens = Arrays.asList(src.split(",", -1));

        List<String> trimmed = tokens.stream()
                .map(String::trim)
                .collect(Collectors.toList());

        if (trimmed.isEmpty() || trimmed.stream().anyMatch(String::isEmpty)) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
        Set<String> set = new HashSet<>(trimmed);
        if (set.size() != trimmed.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
        return Cars.fromNames(trimmed);
    }

    public int parseRounds() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String raw = readLine();
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("시도 횟수는 비어 있을 수 없습니다.");
        }
        final String s = raw.trim();
        final int n;
        try {
            n = Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수 형태여야 합니다.");
        }
        if (n < 1) throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        return n;
    }
}