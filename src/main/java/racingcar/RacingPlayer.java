package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;
import java.util.stream.IntStream;

public class RacingPlayer {

    private final HashMap<CarKey, Integer> records = new HashMap<>();
    private final List<String> names;
    private final int times;

    public RacingPlayer(List<String> names, int times) {
        this.names = names;
        this.times = times;
    }

    // 랜덤 전진 결과 저장
    public HashMap<CarKey, Integer> raceAndSaveResult() {
        for (String name : this.names) {
            for (int round = 1; round <= this.times; round++) {
                int score = 0;
                // 회차만큼 난수 뽑기
                for (int attempt = 0; attempt < round; attempt++) {
                    int randomNumber = Randoms.pickNumberInRange(0, 9);
                    // 4보다 큰 수 전진
                    if (randomNumber >= 4) {
                        score++;
                    }
                    this.records.put(new CarKey(name, round), score);
                }
            }
        }
        return this.records;
    }

    // 이름과 총 점수 저장
    public List<String> calculateTotalScores() {
        HashMap<String, Integer> totalScores = new HashMap<>();
        for (String name : names) {
            int total = IntStream.rangeClosed(1, times) // 0부터 times 포함의 intStream
                    // getOrDefault - null safe
                    .map(round -> records.getOrDefault(new CarKey(name, round), 0))
                    .sum();
            totalScores.put(name, total);
        }
        int maxScore = getMaxScore(totalScores);
        return getWinnersList(totalScores, maxScore);
    }

    private int getMaxScore(HashMap<String, Integer> totalScores) {
        return Collections.max(totalScores.values());
    }

    private List<String> getWinnersList(HashMap<String, Integer> totalScores, int maxScore) {
        // 우승자 리스트
        List<String> winners = new ArrayList<>();
        return winners = totalScores.entrySet()
                .stream()
                .filter(name -> name.getValue() == maxScore)
                .map(Map.Entry::getKey)
                .toList();
    }

}
