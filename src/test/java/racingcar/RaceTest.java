package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.MoveRule;
import racingcar.domain.Race;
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

        List<List<Car>> snapshots = race.getRoundSnapshots();
        assertThat(snapshots).hasSize(1);

        List<Car> round1 = snapshots.get(0);
        assertThat(round1.get(0).getName()).isEqualTo("pobi");
        assertThat(round1.get(0).getPosition()).isEqualTo(1);

        assertThat(round1.get(1).getName()).isEqualTo("woni");
        assertThat(round1.get(1).getPosition()).isEqualTo(0);

        assertThat(round1.get(2).getName()).isEqualTo("jun");
        assertThat(round1.get(2).getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("여러 라운드를 반복할 경우 이동이 누적된다")
    void play_multipleRounds_accumulatesMovement() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        Car car3 = new Car("jun");

        Cars cars = new Cars(Arrays.asList(car1, car2, car3));

        FakeNumberGenerator numberGenerator = new FakeNumberGenerator(
                4,3,4,
                3,3,9
        );

        MoveRule moveRule = new MoveRule();

        int attemptCount = 2;

        Race race = new Race(cars, attemptCount, numberGenerator, moveRule);

        race.play();

        assertThat(car1.getPosition()).isEqualTo(1);
        assertThat(car2.getPosition()).isEqualTo(0);
        assertThat(car3.getPosition()).isEqualTo(2);

        List<List<Car>> snapshots = race.getRoundSnapshots();
        assertThat(snapshots).hasSize(2);

        List<Car> round1 = snapshots.get(0);
        assertThat(round1.get(0).getPosition()).isEqualTo(1); // car1 after round1
        assertThat(round1.get(1).getPosition()).isEqualTo(0); // car2 after round1
        assertThat(round1.get(2).getPosition()).isEqualTo(1); // car3 after round1

        List<Car> round2 = snapshots.get(1);
        assertThat(round2.get(0).getPosition()).isEqualTo(1); // car1 final
        assertThat(round2.get(1).getPosition()).isEqualTo(0); // car2 final
        assertThat(round2.get(2).getPosition()).isEqualTo(2); // car3 final
    }

    /**
     * 테스트용 NumberGenerator.
     * 생성자에 넣은 값들을 순서대로 next()로 반환한다.
     * Race는 각 라운드마다 각 자동차마다 next()를 한 번씩 호출한다고 가정한다.
     */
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
