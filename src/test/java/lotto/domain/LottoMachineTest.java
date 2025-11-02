package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoMachineTest {

    @DisplayName("구입 금액에 맞는 개수의 로또를 발행한다")
    @Test
    void 로또_발행() {
        var purchaseAmount = Money.from(5000);
        var machine = new LottoMachine();

        var lottos = machine.issue(purchaseAmount);

        assertThat(lottos).hasSize(5);
    }

    @DisplayName("발행된 각 로또는 6개의 번호를 가진다")
    @Test
    void 발행된_로또_번호_개수() {
        var purchaseAmount = Money.from(3000);
        var machine = new LottoMachine();

        var lottos = machine.issue(purchaseAmount);

        lottos.forEach(lotto ->
                assertThat(lotto.getNumbers()).hasSize(6)
        );
    }

    @DisplayName("1000원 단위가 아닌 금액으로 발행하면 예외가 발생한다")
    @Test
    void 천원_단위_아닌_금액_예외() {
        var purchaseAmount = Money.from(5500);
        var machine = new LottoMachine();

        assertThatThrownBy(() -> machine.issue(purchaseAmount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("0원으로 발행하면 빈 리스트를 반환한다")
    @Test
    void 영원으로_발행() {
        var purchaseAmount = Money.from(0);
        var machine = new LottoMachine();

        var lottos = machine.issue(purchaseAmount);

        assertThat(lottos).isEmpty();
    }
}
