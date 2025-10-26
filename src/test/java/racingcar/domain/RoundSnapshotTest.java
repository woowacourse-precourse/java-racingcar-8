package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.*;

public class RoundSnapshotTest {

    @Test
    @DisplayName("Car 리스트가 CarSnapshot 리스트로 정상 변환된다")
    void Car에서_CarSnapshot으로_변환() {
        assertSimpleTest(() -> {
            // given
            Car pobi = new Car("pobi");
            pobi.move(true); // 위치 1
            Car woni = new Car("woni");
            woni.move(false); // 위치 0

            List<Car> cars = List.of(pobi, woni);

            // when
            RoundSnapshot snapshot = new RoundSnapshot(cars);

            // then
            List<CarSnapshot> carSnapshots = snapshot.getCars();

            assertThat(carSnapshots)
                    .extracting(CarSnapshot::name)
                    .containsExactly("pobi", "woni");

            assertThat(carSnapshots)
                    .extracting(CarSnapshot::position)
                    .containsExactly(1, 0);
        });
    }

    @Test
    @DisplayName("RoundSnapshot의 CarSnapshot 리스트는 불변이어야 한다")
    void RoundSnapshot_불변성_확인() {
        assertSimpleTest(() -> {
            Car pobi = new Car("pobi");
            RoundSnapshot snapshot = new RoundSnapshot(List.of(pobi));

            List<CarSnapshot> snapshots = snapshot.getCars();

            assertThatThrownBy(() -> snapshots.add(new CarSnapshot("new", 1)))
                    .isInstanceOf(UnsupportedOperationException.class);
        });
    }

}
