package racingcar.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RaceTest {

    @Test
    @DisplayName("Race 생성 시 자동차 목록이 정상적으로 초기화된다")
    void createRaceWithCarList() {
        List<String> carNames = List.of("pobi", "woni", "jun");

        Race race = Race.create(carNames, 5);

        assertThat(race.getCars()).hasSize(3);
    }

    @Test
    @DisplayName("자동차가 1대만 있을 때 정상적으로 우승자를 찾는다")
    void findWinnerWithOneCar() {
        List<String> carNames = List.of("pobi");
        Race race = Race.create(carNames, 1);

        race.start();
        List<Car> winners = race.getWinners();

        assertThat(winners).hasSize(1);
        assertThat(winners.get(0).getName()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("모든 자동차가 같은 위치에 있으면 모두 우승자다")
    void findMultipleWinnersWithSamePosition() {
        List<String> carNames = List.of("pobi", "woni", "jun");
        Race race = Race.create(carNames, 0);

        List<Car> winners = race.getWinners();

        assertThat(winners).hasSize(3);
        assertThat(winners.stream().map(Car::getName))
            .containsExactlyInAnyOrder("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("시도 횟수가 0일 때 모든 자동차 위치는 0이다")
    void raceWithZeroAttempts() {
        List<String> carNames = List.of("pobi", "woni");
        Race race = Race.create(carNames, 0);

        race.getCars().forEach(car -> assertThat(car.getPosition()).isEqualTo(0));
    }

    @Test
    @DisplayName("가장 많이 전진한 자동차만 우승자로 선정된다")
    void findWinnerWithMaxPosition() {
        List<String> carNames = List.of("pobi", "woni", "jun");
        Race race = Race.create(carNames, 10);

        race.start();
        List<Car> winners = race.getWinners();

        int maxPosition = race.getCars().stream()
            .mapToInt(Car::getPosition)
            .max()
            .orElse(0);

        winners.forEach(winner ->
            assertThat(winner.getPosition()).isEqualTo(maxPosition)
        );
    }
}
