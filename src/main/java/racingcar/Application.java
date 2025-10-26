package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String nameLine = Console.readLine();
        List<String> names = parseNames(nameLine);
    }

    static List<String> parseNames(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
        return new ArrayList<>(Arrays.asList(line.split(",")));
    }
}