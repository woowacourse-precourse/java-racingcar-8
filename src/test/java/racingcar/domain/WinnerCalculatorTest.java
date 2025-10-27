package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

class WinnerCalculatorTest {

    /** 테스트용 고정 위치 Car 더블 */
    static class FixedCar extends Car {
        private final int fixedPosition;

        FixedCar(String name, int position) {
            super(name);
            this.fixedPosition = position;
        }

        @Override
        public int getPosition() {
            return fixedPosition;
        }

        @Override
        public boolean isAtPosition(int pos) {
            return fixedPosition == pos;
        }

        @Override
        public void move() {
            // 랜덤 이동 무시
        }
    }

    @Test
    @DisplayName("단독 우승자: 한 자동차만 최댓값일 경우 해당 자동차만 반환된다.")
    void 단독_우승자_테스트() {
        assertSimpleTest(() -> {
            Car pobi = new FixedCar("pobi", 3);
            Car woni = new FixedCar("woni", 1);
            Car jun = new FixedCar("jun", 2);

            List<String> winners = WinnerCalculator.calculate(List.of(pobi, woni, jun));

            assertThat(winners).containsExactly("pobi");
        });
    }

    @Test
    @DisplayName("공동 우승자: 여러 자동차가 동일한 최댓값일 경우 모두 반환된다.")
    void 공동_우승자_테스트() {
        assertSimpleTest(() -> {
            Car pobi = new FixedCar("pobi", 2);
            Car woni = new FixedCar("woni", 1);
            Car jun = new FixedCar("jun", 2);

            List<String> winners = WinnerCalculator.calculate(List.of(pobi, woni, jun));

            assertThat(winners).containsExactlyInAnyOrder("pobi", "jun");
        });
    }

    @Test
    @DisplayName("모든 자동차의 위치가 동일할 경우 전체가 우승자로 반환된다.")
    void 전체_우승자_테스트() {
        assertSimpleTest(() -> {
            Car pobi = new FixedCar("pobi", 1);
            Car woni = new FixedCar("woni", 1);
            Car jun = new FixedCar("jun", 1);

            List<String> winners = WinnerCalculator.calculate(List.of(pobi, woni, jun));

            assertThat(winners).containsExactlyInAnyOrder("pobi", "woni", "jun");
        });
    }

    @Test
    @DisplayName("자동차 리스트가 비어 있으면 빈 리스트를 반환한다.")
    void 빈리스트_테스트() {
        assertSimpleTest(() -> {
            List<String> winners = WinnerCalculator.calculate(List.of());
            assertThat(winners).isEmpty();
        });
    }
}
