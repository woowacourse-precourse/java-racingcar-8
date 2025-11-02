package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoNumberTest {

    @DisplayName("1부터 45 사이의 숫자로 로또 번호를 생성한다")
    @ParameterizedTest
    @ValueSource(ints = {1, 23, 45})
    void 유효한_숫자로_로또_번호_생성(int number) {
        var lottoNumber = LottoNumber.from(number);

        assertThat(lottoNumber.value()).isEqualTo(number);
    }

    @DisplayName("1보다 작은 숫자로 로또 번호를 생성하면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {0, -1, -100})
    void 최소값보다_작은_숫자로_생성시_예외_발생(int number) {
        assertThatThrownBy(() -> LottoNumber.from(number))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("45보다 큰 숫자로 로또 번호를 생성하면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {46, 50, 100})
    void 최대값보다_큰_숫자로_생성시_예외_발생(int number) {
        assertThatThrownBy(() -> LottoNumber.from(number))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("같은 숫자의 로또 번호는 동등하다")
    @Test
    void 같은_숫자면_동등하다() {
        var lottoNumber1 = LottoNumber.from(1);
        var lottoNumber2 = LottoNumber.from(1);

        assertThat(lottoNumber1).isEqualTo(lottoNumber2);
    }

    @DisplayName("다른 숫자의 로또 번호는 동등하지 않다")
    @Test
    void 다른_숫자면_동등하지_않다() {
        var lottoNumber1 = LottoNumber.from(1);
        var lottoNumber2 = LottoNumber.from(2);

        assertThat(lottoNumber1).isNotEqualTo(lottoNumber2);
    }
}