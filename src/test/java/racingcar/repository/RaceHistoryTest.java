package racingcar.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatExceptionOfType;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;

class RaceHistoryTest {

    private RaceHistory raceHistory;

    @BeforeEach
    void setUp() {
        raceHistory = new RaceHistory();
    }

    @Test
    @DisplayName("라운드를 기록하면 history에 Car의 복사본이 저장된다")
    void recordRound_ShouldStoreDeepCopies() {
        Car originalCar = TestCarFactory.createAndMoveCar("pobi", 5);
        List<Car> currentRoundCars = List.of(originalCar);

        raceHistory.recordRound(currentRoundCars);

        List<List<Car>> historyList = raceHistory.getHistory();
        assertThat(historyList).hasSize(1);

        List<Car> recordedCars = historyList.get(0);
        assertThat(recordedCars).hasSize(1);

        Car recordedCar = recordedCars.get(0);

        assertThat(recordedCar.getName()).isEqualTo("pobi");
        assertThat(recordedCar.getPosition()).isEqualTo(5);
        assertThat(recordedCar).isNotSameAs(originalCar);
    }

    @Test
    @DisplayName("반환된 history 리스트는 수정할 수 없어야 한다")
    void getHistory_ShouldReturnUnmodifiableList() {
        raceHistory.recordRound(List.of(TestCarFactory.createAndMoveCar("pobi", 1)));

        List<List<Car>> historyList = raceHistory.getHistory();

        assertThatExceptionOfType(UnsupportedOperationException.class)
                .isThrownBy(() -> historyList.add(List.of(new Car("new"))));
    }

    @Test
    @DisplayName("getWinner: history 자체가 비어있을 때(시도 0) 호출하면 빈 리스트를 반환한다")
    void getWinner_WhenHistoryIsEmpty_ShouldReturnEmptyList() {
        assertThat(raceHistory.getHistory()).isEmpty();

        List<Car> winners = raceHistory.getWinner();

        assertThat(winners).isNotNull();
        assertThat(winners).isEmpty();
    }

    @Test
    @DisplayName("단독 우승자가 있는 경우 해당 Car 리스트를 반환한다")
    void getWinner_ShouldReturnSingleWinner() {
        Car winner = TestCarFactory.createAndMoveCar("pobi", 5);
        Car loser = TestCarFactory.createAndMoveCar("crong", 3);
        raceHistory.recordRound(List.of(winner, loser));

        List<Car> winners = raceHistory.getWinner();

        assertThat(winners).hasSize(1);

        Car resultWinner = winners.get(0);
        assertThat(resultWinner.getName()).isEqualTo("pobi");
        assertThat(resultWinner.getPosition()).isEqualTo(5);
    }

    @Test
    @DisplayName("공동 우승자가 있는 경우 모든 우승 Car 리스트를 반환한다")
    void getWinner_ShouldReturnMultipleWinners() {
        Car winner1 = TestCarFactory.createAndMoveCar("pobi", 7);
        Car loser = TestCarFactory.createAndMoveCar("crong", 4);
        Car winner2 = TestCarFactory.createAndMoveCar("honux", 7);
        raceHistory.recordRound(List.of(winner1, loser, winner2));

        List<Car> winners = raceHistory.getWinner();

        assertThat(winners).hasSize(2);
        assertThat(winners)
                .extracting(Car::getName) // 이름만 추출
                .containsExactlyInAnyOrder("pobi", "honux");
    }

    @Test
    @DisplayName("모든 차가 0점인 경우 모두를 공동 우승자로 반환한다")
    void getWinner_ShouldReturnAllWhenAllAtZero() {
        Car car1 = TestCarFactory.createAndMoveCar("pobi", 0);
        Car car2 = TestCarFactory.createAndMoveCar("crong", 0);
        raceHistory.recordRound(List.of(car1, car2));

        List<Car> winners = raceHistory.getWinner();

        assertThat(winners).hasSize(2);
        assertThat(winners)
                .extracting(Car::getName)
                .containsExactlyInAnyOrder("pobi", "crong");
    }

    @Test
    @DisplayName("여러 라운드가 있을 경우 마지막 라운드 기준으로 우승자를 반환한다")
    void getWinner_ShouldReturnWinnerFromLastRound() {
        List<Car> round1 = List.of(
                TestCarFactory.createAndMoveCar("pobi", 5),
                TestCarFactory.createAndMoveCar("crong", 3)
        );
        raceHistory.recordRound(round1);

        List<Car> round2 = List.of(
                TestCarFactory.createAndMoveCar("pobi", 6),
                TestCarFactory.createAndMoveCar("crong", 8)
        );
        raceHistory.recordRound(round2);

        List<Car> winners = raceHistory.getWinner();

        assertThat(raceHistory.getHistory()).hasSize(2);

        assertThat(winners).hasSize(1);
        assertThat(winners.get(0).getName()).isEqualTo("crong");
        assertThat(winners.get(0).getPosition()).isEqualTo(8);
    }

}