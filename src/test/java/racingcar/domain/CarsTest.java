package racingcar.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class CarsTest {

    @Test
    void 하나_이상_자동차_필수() {
        assertThatThrownBy(() -> new Cars(new String[]{}))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 전진_정책에_따라_일괄_이동() {
        Cars cars = new Cars(new String[]{"a", "b", "c"});
        StubPolicy policy = new StubPolicy(true, false, true);
        cars.advanceAll(policy);
        assertThat(cars.getValues().get(0).getPosition()).isEqualTo(1);
        assertThat(cars.getValues().get(1).getPosition()).isEqualTo(0);
        assertThat(cars.getValues().get(2).getPosition()).isEqualTo(1);
    }

    @Test
    void 우승자_단독과_공동() {
        Cars cars = new Cars(new String[]{"pobi", "woni", "jun"});
        // 1라운드: pobi+1, woni+0, jun+1
        cars.advanceAll(new StubPolicy(true, false, true));
        // 2라운드: pobi+1, woni+1, jun+0
        cars.advanceAll(new StubPolicy(true, true, false));

        List<String> winners = cars.winnerNames();
        assertThat(winners).containsExactlyInAnyOrder("pobi");
        assertThat(cars.maxPosition()).isEqualTo(2);

        // 공동 우승 만들기: woni 한 번 더 전진
        cars.advanceAll(new StubPolicy(false, true, false));
        List<String> tie = cars.winnerNames();
        assertThat(tie).containsExactlyInAnyOrder("pobi", "woni");
    }
}
