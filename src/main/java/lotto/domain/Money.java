package lotto.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Money(int amount) {
    private static final int MIN_AMOUNT = 0;
    private static final int PROFIT_RATE_SCALE = 1;

    public Money {
        validate(amount);
    }

    public static Money from(int amount) {
        return new Money(amount);
    }

    private void validate(int amount) {
        if (amount < MIN_AMOUNT) {
            throw new IllegalArgumentException("[ERROR] 금액은 0 이상이어야 합니다.");
        }
    }

    public boolean isDivisibleBy(int unit) {
        return amount % unit == 0;
    }

    public int divideBy(int unit) {
        return amount / unit;
    }

    public Money add(Money other) {
        return Money.from(this.amount + other.amount);
    }

    public double calculateProfitRate(Money prize) {
        if (this.amount == 0) {
            return 0.0;
        }

        var profitRate = BigDecimal.valueOf(prize.amount)
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(this.amount), PROFIT_RATE_SCALE, RoundingMode.HALF_UP);

        return profitRate.doubleValue();
    }
}
