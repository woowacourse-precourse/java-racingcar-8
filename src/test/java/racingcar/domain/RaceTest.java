package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.value.CarName;

class RaceTest {

    @Test
    @DisplayName("Race를 생성한다")
    void createRace() {
        // given
        List<Car> cars = List.of(
                new Car(new CarName("pobi")),
                new Car(new CarName("woni"))
        );
        Grid grid = new Grid(cars);
        NumberSource numberSource = () -> 4;

        // when
        Race race = new Race(grid, numberSource);

        // then
        assertThat(race.entries()).hasSize(2);
    }

    @Test
    @DisplayName("advanceRound 메서드는 한 라운드를 진행한다")
    void advanceRound() {
        // given
        List<Car> cars = List.of(
                new Car(new CarName("pobi")),
                new Car(new CarName("woni"))
        );
        Grid grid = new Grid(cars);
        NumberSource numberSource = () -> 4; // 항상 전진

        Race race = new Race(grid, numberSource);

        // when
        race.advanceRound();

        // then
        assertThat(race.entries().get(0).positionValue()).isEqualTo(1);
        assertThat(race.entries().get(1).positionValue()).isEqualTo(1);
    }

    @Test
    @DisplayName("advanceRound 메서드를 여러 번 호출하면 여러 라운드가 진행된다")
    void advanceRoundMultipleTimes() {
        // given
        List<Car> cars = List.of(
                new Car(new CarName("pobi")),
                new Car(new CarName("woni"))
        );
        Grid grid = new Grid(cars);
        NumberSource numberSource = () -> 4; // 항상 전진

        Race race = new Race(grid, numberSource);

        // when
        race.advanceRound();
        race.advanceRound();
        race.advanceRound();

        // then
        assertThat(race.entries().get(0).positionValue()).isEqualTo(3);
        assertThat(race.entries().get(1).positionValue()).isEqualTo(3);
    }

    @Test
    @DisplayName("advanceRound에서 각 자동차마다 다른 랜덤 값을 적용한다")
    void advanceRoundWithDifferentRandomValues() {
        // given
        List<Car> cars = List.of(
                new Car(new CarName("pobi")),
                new Car(new CarName("woni")),
                new Car(new CarName("jun"))
        );
        Grid grid = new Grid(cars);

        // 순서대로 4(전진), 2(정지), 5(전진) 반환
        int[] values = {4, 2, 5};
        int[] index = {0};
        NumberSource numberSource = () -> values[index[0]++];

        Race race = new Race(grid, numberSource);

        // when
        race.advanceRound();

        // then
        assertThat(race.entries().get(0).positionValue()).isEqualTo(1); // pobi 전진
        assertThat(race.entries().get(1).positionValue()).isEqualTo(0); // woni 정지
        assertThat(race.entries().get(2).positionValue()).isEqualTo(1); // jun 전진
    }

    @Test
    @DisplayName("entries 메서드는 모든 자동차를 반환한다")
    void entries() {
        // given
        List<Car> cars = List.of(
                new Car(new CarName("pobi")),
                new Car(new CarName("woni")),
                new Car(new CarName("jun"))
        );
        Grid grid = new Grid(cars);
        NumberSource numberSource = () -> 4;

        Race race = new Race(grid, numberSource);

        // when
        List<Car> entries = race.entries();

        // then
        assertThat(entries).hasSize(3);
        assertThat(entries).extracting(Car::name)
                .containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("winners 메서드는 가장 많이 전진한 자동차를 반환한다")
    void winners() {
        // given
        List<Car> cars = List.of(
                new Car(new CarName("pobi")),
                new Car(new CarName("woni")),
                new Car(new CarName("jun"))
        );
        Grid grid = new Grid(cars);

        // 2라운드 진행: pobi는 항상 전진, woni는 정지, jun은 1번 전진
        int[] values = {4, 2, 5, 4, 2, 3}; // 라운드1: 4,2,5 / 라운드2: 4,2,3
        int[] index = {0};
        NumberSource numberSource = () -> values[index[0]++];

        Race race = new Race(grid, numberSource);

        // when
        race.advanceRound(); // 라운드 1
        race.advanceRound(); // 라운드 2

        List<Car> winners = race.winners();

        // then
        assertThat(winners).hasSize(1);
        assertThat(winners.get(0).name()).isEqualTo("pobi");
        assertThat(winners.get(0).positionValue()).isEqualTo(2);
    }

    @Test
    @DisplayName("winners 메서드는 공동 우승자를 모두 반환한다")
    void winnersWithTie() {
        // given
        List<Car> cars = List.of(
                new Car(new CarName("pobi")),
                new Car(new CarName("woni")),
                new Car(new CarName("jun"))
        );
        Grid grid = new Grid(cars);

        // pobi와 jun은 2번, woni는 1번 전진
        int[] values = {4, 4, 5, 5, 2, 4}; // 라운드1: 4,4,5 / 라운드2: 5,2,4
        int[] index = {0};
        NumberSource numberSource = () -> values[index[0]++];

        Race race = new Race(grid, numberSource);

        // when
        race.advanceRound(); // 라운드 1
        race.advanceRound(); // 라운드 2

        List<Car> winners = race.winners();

        // then
        assertThat(winners).hasSize(2);
        assertThat(winners).extracting(Car::name)
                .containsExactlyInAnyOrder("pobi", "jun");
        assertThat(winners.get(0).positionValue()).isEqualTo(2);
        assertThat(winners.get(1).positionValue()).isEqualTo(2);
    }
}
