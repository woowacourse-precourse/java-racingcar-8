package racingcar.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RaceTest {

    @Test
    void 경주_생성_테스트() {
        List<Car> cars = List.of(new Car("pobi"), new Car("woni"));
        Race race = new Race(cars, 5, () -> 5);

        assertThat(race.getParticipants()).hasSize(2);
        assertThat(race.getCurrentRound()).isEqualTo(0);
        assertThat(race.hasNextRound()).isTrue();
    }

    @Test
    void 총_라운드가_1보다_작으면_예외_발생() {
        List<Car> cars = List.of(new Car("pobi"));
        assertThatThrownBy(() -> new Race(cars, 0, () -> 5))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("총 라운드는 1라운드 이상이어야 합니다");
    }

    @Test
    void 한_라운드_진행_테스트() {
        List<Car> cars = List.of(new Car("pobi"), new Car("woni"));
        Race race = new Race(cars, 2, () -> 5);

        race.playRound();

        assertThat(race.getCurrentRound()).isEqualTo(1);
        assertThat(race.hasNextRound()).isTrue();
        assertThat(race.getParticipants()).allMatch(car -> car.getPosition() == 1);
    }

    @Test
    void 모든_라운드_진행_테스트() {
        List<Car> cars = List.of(new Car("pobi"), new Car("woni"));
        int[] values = {5, 2};
        int[] index = {0};
        Race race = new Race(cars, 2, () -> values[index[0]++ / 2]);

        race.playRound(); // 5, 5 -> both move
        race.playRound(); // 2, 2 -> both stop

        assertThat(race.getCurrentRound()).isEqualTo(2);
        assertThat(race.hasNextRound()).isFalse();
        assertThat(race.getParticipants()).allMatch(car -> car.getPosition() == 1);
    }

    @Test
    void 총_라운드_초과시_예외_발생() {
        List<Car> cars = List.of(new Car("pobi"));
        Race race = new Race(cars, 1, () -> 5);

        race.playRound();

        assertThatThrownBy(race::playRound)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("자동차 경주가 종료되었습니다");
    }

    @Test
    void 우승자_확인_테스트() {
        List<Car> cars = List.of(new Car("pobi"), new Car("woni"), new Car("jun"));
        Race race = new Race(cars, 3, () -> 5); // Always return 5 (>= 4)

        race.playRound();
        race.playRound();
        race.playRound();

        List<Car> winners = race.getWinners();
        assertThat(winners).hasSize(3);
        assertThat(winners).allMatch(car -> car.getPosition() == 3);
    }

    @Test
    void 경주_종료_전_우승자_조회시_예외_발생() {
        List<Car> cars = List.of(new Car("pobi"));
        Race race = new Race(cars, 2, () -> 5);

        race.playRound();

        assertThatThrownBy(race::getWinners)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("아직 우승자가 결정되지 않았습니다");
    }
}
