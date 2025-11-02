package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MoneyTest {

    @DisplayName("양수 금액으로 Money 객체를 생성한다")
    @ParameterizedTest
    @ValueSource(ints = {1000, 5000, 10000})
    void 양수_금액으로_생성(int amount) {
        var money = Money.from(amount);

        assertThat(money.amount()).isEqualTo(amount);
    }

    @DisplayName("음수 금액으로 생성하면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {-1, -1000, -5000})
    void 음수로_생성시_예외_발생(int amount) {
        assertThatThrownBy(() -> Money.from(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("0원으로 Money 객체를 생성한다")
    @Test
    void 영원으로_생성() {
        var money = Money.from(0);

        assertThat(money.amount()).isEqualTo(0);
    }

    @DisplayName("특정 단위로 나누어떨어지는지 확인한다")
    @Test
    void 단위로_나누어떨어지는지_확인() {
        var money = Money.from(5000);

        assertThat(money.isDivisibleBy(1000)).isTrue();
        assertThat(money.isDivisibleBy(2500)).isTrue();
        assertThat(money.isDivisibleBy(3000)).isFalse();
    }

    @DisplayName("특정 단위로 나눈 몫을 계산한다")
    @Test
    void 단위로_나눈_몫_계산() {
        var money = Money.from(8000);

        assertThat(money.divideBy(1000)).isEqualTo(8);
        assertThat(money.divideBy(2000)).isEqualTo(4);
    }

    @DisplayName("금액을 더한다")
    @Test
    void 금액_더하기() {
        var money1 = Money.from(3000);
        var money2 = Money.from(2000);

        var result = money1.add(money2);

        assertThat(result.amount()).isEqualTo(5000);
    }

    @DisplayName("수익률을 계산한다")
    @Test
    void 수익률_계산() {
        var investment = Money.from(8000);
        var prize = Money.from(5000);

        var profitRate = investment.calculateProfitRate(prize);

        assertThat(profitRate).isEqualTo(62.5);
    }

    @DisplayName("같은 금액은 동등하다")
    @Test
    void 같은_금액은_동등() {
        var money1 = Money.from(1000);
        var money2 = Money.from(1000);

        assertThat(money1).isEqualTo(money2);
    }
}
