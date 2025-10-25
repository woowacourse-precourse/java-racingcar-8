package racingcar;

import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class OutputView {
    public void printTitle() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public void printRound(Map<String, Integer> positions) {
        for (String name : positions.keySet()) {
            int pos = positions.get(name);
            System.out.println(name + " : " + "-".repeat(pos));
        }
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        StringJoiner joiner = new StringJoiner(", ");
        for (String w : winners) joiner.add(w);
        System.out.println("최종 우승자 : " + joiner);
    }
}
