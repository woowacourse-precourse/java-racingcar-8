package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RaceTest {

    @Test
    @DisplayName("tick() 호출 시 각 자동차가 이동 또는 정지한다")
    void tick_incrementsEachCarOncePerRound() {
        Cars cars = new Cars(List.of(new Car("pobi"), new Car("woni")));
        Race race = new Race(cars);

        race.tick(new StubMoveStrategy(true));
        race.tick(new StubMoveStrategy(false));
        race.tick(new StubMoveStrategy(true));

        assertEquals(2, cars.getCars().get(0).getPosition());
        assertEquals(2, cars.getCars().get(1).getPosition());
    }

    @Test
    @DisplayName("winners()는 가장 멀리 간 자동차를 입력 순서대로 반환한다")
    void winners_returnsAllFarthestCarsInOrder() {
        Cars cars = new Cars(List.of(new Car("pobi"), new Car("jun")));
        Race race = new Race(cars);

        race.tick(new StubMoveStrategy(true));
        List<Car> winners = race.winners();
        List<String> winnerNames = winners.stream()
                .map(Car::getName)
                .toList();

        assertEquals(List.of("pobi", "jun"), winnerNames);
    }
}