package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.CarSnapshot;
import racingcar.domain.Cars;
import racingcar.domain.MoveRule;
import racingcar.domain.Race;
import racingcar.domain.RoundSnapshot;
import racingcar.domain.generator.NumberGenerator;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class RaceTest {

    @Test
    @DisplayName("한 라운드에서 각 자동차는 난수(0~9)를 받고 MoveRule에 따라 전진 여부가 결정된다")
    void play_singleRound_movesCarsAccordingToRule() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        Car car3 = new Car("jun");

        Cars cars = new Cars(Arrays.asList(car1, car2, car3));

        FakeNumberGenerator numberGenerator = new FakeNumberGenerator(
                4, 3, 4
        );

        MoveRule moveRule = new MoveRule();

        int attemptCount = 1;

        Race race = new Race(cars, attemptCount, numberGenerator, moveRule);

        race.play();

        assertThat(car1.getPosition()).isEqualTo(1);
        assertThat(car2.getPosition()).isEqualTo(0);
        assertThat(car3.getPosition()).isEqualTo(1);

        List<RoundSnapshot> snapshots = race.getRoundSnapshots();
        assertThat(snapshots).hasSize(1);

        RoundSnapshot round1 = snapshots.get(0);
        List<CarSnapshot> carsAfterRound1 = round1.getCars();
        assertThat(carsAfterRound1).hasSize(3);

        assertThat(carsAfterRound1.get(0).getName()).isEqualTo("pobi");
        assertThat(carsAfterRound1.get(0).getPosition()).isEqualTo(1);

        assertThat(carsAfterRound1.get(1).getName()).isEqualTo("woni");
        assertThat(carsAfterRound1.get(1).getPosition()).isEqualTo(0);

        assertThat(carsAfterRound1.get(2).getName()).isEqualTo("jun");
        assertThat(carsAfterRound1.get(2).getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("여러 라운드를 반복할 경우 이동이 누적되고 각 라운드 종료 시점 상태가 스냅샷에 저장된다")
    void play_multipleRounds_accumulatesMovement() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        Car car3 = new Car("jun");

        Cars cars = new Cars(Arrays.asList(car1, car2, car3));

        FakeNumberGenerator numberGenerator = new FakeNumberGenerator(
                4, 3, 4,
                3, 3, 9
        );

        MoveRule moveRule = new MoveRule();

        int attemptCount = 2;

        Race race = new Race(cars, attemptCount, numberGenerator, moveRule);

        race.play();

        assertThat(car1.getPosition()).isEqualTo(1);
        assertThat(car2.getPosition()).isEqualTo(0);
        assertThat(car3.getPosition()).isEqualTo(2);

        List<RoundSnapshot> snapshots = race.getRoundSnapshots();
        assertThat(snapshots).hasSize(2);

        RoundSnapshot round1 = snapshots.get(0);
        List<CarSnapshot> afterRound1 = round1.getCars();
        assertThat(afterRound1).hasSize(3);
        assertThat(afterRound1.get(0).getPosition()).isEqualTo(1);
        assertThat(afterRound1.get(1).getPosition()).isEqualTo(0);
        assertThat(afterRound1.get(2).getPosition()).isEqualTo(1);

        RoundSnapshot round2 = snapshots.get(1);
        List<CarSnapshot> afterRound2 = round2.getCars();
        assertThat(afterRound2).hasSize(3);
        assertThat(afterRound2.get(0).getPosition()).isEqualTo(1);
        assertThat(afterRound2.get(1).getPosition()).isEqualTo(0);
        assertThat(afterRound2.get(2).getPosition()).isEqualTo(2);
    }

    private static class FakeNumberGenerator implements NumberGenerator {
        private final int[] sequence;
        private int index = 0;

        private FakeNumberGenerator(int... sequence) {
            this.sequence = sequence;
        }

        @Override
        public int next() {
            int value = sequence[index];
            index++;
            return value;
        }
    }
}
