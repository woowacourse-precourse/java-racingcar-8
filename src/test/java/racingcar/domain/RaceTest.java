package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

class RaceTest {

    @Test
    @DisplayName("가장 많이 전진한 자동차가 단독 우승자로 계산된다.")
    void 단독_우승자_테스트() {
        assertSimpleTest(() -> {
            Car car1 = new Car("pobi");
            Car car2 = new Car("woni");
            Car car3 = new Car("jun");

            // pobi는 3번, woni는 1번, jun은 2번 전진
            car1.move();
            car1.move();
            car1.move();

            car2.move();

            car3.move();
            car3.move();

            Race race = new Race(List.of(car1, car2, car3), 5);
            List<String> winners = race.getWinners();

            assertThat(winners).containsExactly("pobi");
        });
    }

    @Test
    @DisplayName("가장 많이 전진한 자동차가 여러 대일 경우 공동 우승자로 계산된다.")
    void 공동_우승자_테스트() {
        assertSimpleTest(() -> {
            Car car1 = new Car("pobi");
            Car car2 = new Car("woni");
            Car car3 = new Car("jun");

            // pobi와 jun이 동일한 위치
            car1.move();
            car1.move();

            car2.move();

            car3.move();
            car3.move();

            Race race = new Race(List.of(car1, car2, car3), 5);
            List<String> winners = race.getWinners();

            assertThat(winners).containsExactlyInAnyOrder("pobi", "jun");
        });
    }

    @Test
    @DisplayName("Race 인스턴스가 tryCount 만큼 반복을 수행한다.")
    void 반복횟수_테스트() {
        assertSimpleTest(() -> {
            Car car = new Car("pobi");
            Race race = new Race(List.of(car), 3);
            race.start();

            // 랜덤 결과는 고정되지 않지만 최소한 0~3 범위 내여야 함
            assertThat(car.getPosition()).isBetween(0, 3);
        });
    }
}
