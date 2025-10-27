package racingcar.io;

import racingcar.domain.CarSnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public class ResultFormatter {

    private ResultFormatter() {
    }

    public static List<String> formatRoundSnapshots(List<CarSnapshot> snapshots) {
        List<String> results = new ArrayList<>();
        for (CarSnapshot snapshot : snapshots) {
            StringBuilder sb = new StringBuilder();
            sb.append(snapshot.getName()).append(" : ");
            sb.append("-".repeat(snapshot.getPosition()));
            results.add(sb.toString());
        }
        return results;
    }

    public static String formatWinners(List<String> winners) {
        StringJoiner joiner = new StringJoiner(", ");
        for (String name : winners) {
            joiner.add(name);
        }
        return "최종 우승자 : " + joiner.toString();
    }
}
