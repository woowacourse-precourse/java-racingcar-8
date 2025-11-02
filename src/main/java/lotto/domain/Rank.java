package lotto.domain;

import java.util.Arrays;

public enum Rank {
    FIRST(6, false, Money.from(2_000_000_000)),
    SECOND(5, true, Money.from(30_000_000)),
    THIRD(5, false, Money.from(1_500_000)),
    FOURTH(4, false, Money.from(50_000)),
    FIFTH(3, false, Money.from(5_000)),
    NONE(0, false, Money.from(0));

    private final int matchCount;
    private final boolean requireBonusMatch;
    private final Money prizeMoney;

    Rank(int matchCount, boolean requireBonusMatch, Money prizeMoney) {
        this.matchCount = matchCount;
        this.requireBonusMatch = requireBonusMatch;
        this.prizeMoney = prizeMoney;
    }

    public static Rank from(int matchCount, boolean bonusMatch) {
        return Arrays.stream(values())
                .filter(rank -> rank.matches(matchCount, bonusMatch))
                .findFirst()
                .orElse(NONE);
    }

    private boolean matches(int matchCount, boolean bonusMatch) {
        if (this == NONE) {
            return false;
        }
        return this.matchCount == matchCount && this.requireBonusMatch == bonusMatch;
    }

    public Money getPrizeMoney() {
        return prizeMoney;
    }

    public boolean isWinning() {
        return this != NONE;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public boolean requiresBonusMatch() {
        return requireBonusMatch;
    }
}