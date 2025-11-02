package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> result;

    public LottoResult() {
        this.result = initializeResult();
    }

    private Map<Rank, Integer> initializeResult() {
        var rankMap = new EnumMap<Rank, Integer>(Rank.class);
        for (var rank : Rank.values()) {
            rankMap.put(rank, 0);
        }
        return rankMap;
    }

    public void addRank(Rank rank) {
        result.merge(rank, 1, Integer::sum);
    }

    public int getCountByRank(Rank rank) {
        return result.getOrDefault(rank, 0);
    }

    public Money calculateTotalPrize() {
        return result.entrySet().stream()
                .map(entry -> calculatePrize(entry.getKey(), entry.getValue()))
                .reduce(Money.from(0), Money::add);
    }

    private Money calculatePrize(Rank rank, int count) {
        return Money.from(rank.getPrizeMoney().amount() * count);
    }

    public Map<Rank, Integer> getStatistics() {
        return Map.copyOf(result);
    }
}
