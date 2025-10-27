package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.value.CarName;

class GridTest {

    @Test
    @DisplayName("자동차 리스트로 Grid를 생성한다")
    void createGrid() {
        // given
        List<Car> cars = List.of(
                new Car(new CarName("pobi")),
                new Car(new CarName("woni"))
        );

        // when
        Grid grid = new Grid(cars);

        // then
        assertThat(grid.entries()).hasSize(2);
    }

    @Test
    @DisplayName("빈 자동차 리스트로 Grid를 생성하면 예외가 발생한다")
    void createGridWithEmptyList() {
        // given
        List<Car> cars = new ArrayList<>();

        // when & then
        assertThatThrownBy(() -> new Grid(cars))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차는 한 대 이상이어야 합니다.");
    }

    @Test
    @DisplayName("null 리스트로 Grid를 생성하면 예외가 발생한다")
    void createGridWithNull() {
        // when & then
        assertThatThrownBy(() -> new Grid(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차는 한 대 이상이어야 합니다.");
    }

    @Test
    @DisplayName("중복된 이름의 자동차로 Grid를 생성하면 예외가 발생한다")
    void createGridWithDuplicateNames() {
        // given
        List<Car> cars = List.of(
                new Car(new CarName("pobi")),
                new Car(new CarName("pobi"))
        );

        // when & then
        assertThatThrownBy(() -> new Grid(cars))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 중복될 수 없습니다.");
    }

    @Test
    @DisplayName("moveAll 메서드는 모든 자동차를 이동시킨다")
    void moveAll() {
        // given
        List<Car> cars = List.of(
                new Car(new CarName("pobi")),
                new Car(new CarName("woni"))
        );
        Grid grid = new Grid(cars);
        NumberSource numberSource = () -> 4; // 항상 전진

        // when
        grid.moveAll(numberSource);

        // then
        assertThat(grid.entries().get(0).positionValue()).isEqualTo(1);
        assertThat(grid.entries().get(1).positionValue()).isEqualTo(1);
    }

    @Test
    @DisplayName("moveAll 메서드는 각 자동차마다 다른 랜덤 값을 적용한다")
    void moveAllWithDifferentRandomValues() {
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

        // when
        grid.moveAll(numberSource);

        // then
        assertThat(grid.entries().get(0).positionValue()).isEqualTo(1); // pobi 전진
        assertThat(grid.entries().get(1).positionValue()).isEqualTo(0); // woni 정지
        assertThat(grid.entries().get(2).positionValue()).isEqualTo(1); // jun 전진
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

        // pobi: 3번 전진, woni: 1번 전진, jun: 2번 전진
        cars.get(0).tryMove(4);
        cars.get(0).tryMove(5);
        cars.get(0).tryMove(6);
        cars.get(1).tryMove(4);
        cars.get(2).tryMove(4);
        cars.get(2).tryMove(5);

        // when
        List<Car> winners = grid.winners();

        // then
        assertThat(winners).hasSize(1);
        assertThat(winners.get(0).name()).isEqualTo("pobi");
        assertThat(winners.get(0).positionValue()).isEqualTo(3);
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

        // pobi: 2번 전진, woni: 1번 전진, jun: 2번 전진
        cars.get(0).tryMove(4);
        cars.get(0).tryMove(5);
        cars.get(1).tryMove(4);
        cars.get(2).tryMove(4);
        cars.get(2).tryMove(5);

        // when
        List<Car> winners = grid.winners();

        // then
        assertThat(winners).hasSize(2);
        assertThat(winners).extracting(Car::name)
                .containsExactlyInAnyOrder("pobi", "jun");
        assertThat(winners.get(0).positionValue()).isEqualTo(2);
        assertThat(winners.get(1).positionValue()).isEqualTo(2);
    }

    @Test
    @DisplayName("아무도 전진하지 않은 경우 모두가 우승자다")
    void winnersWithAllZero() {
        // given
        List<Car> cars = List.of(
                new Car(new CarName("pobi")),
                new Car(new CarName("woni"))
        );
        Grid grid = new Grid(cars);

        // when
        List<Car> winners = grid.winners();

        // then
        assertThat(winners).hasSize(2);
        assertThat(winners).extracting(Car::name)
                .containsExactlyInAnyOrder("pobi", "woni");
    }

    @Test
    @DisplayName("entries 메서드는 불변 리스트를 반환한다")
    void entriesReturnImmutableList() {
        // given
        List<Car> cars = new ArrayList<>();
        cars.add(new Car(new CarName("pobi")));
        Grid grid = new Grid(cars);

        // when
        List<Car> entries = grid.entries();

        // then
        assertThatThrownBy(() -> entries.add(new Car(new CarName("woni"))))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}