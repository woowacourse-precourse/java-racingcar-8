package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarsTest {
    @Test
    @DisplayName("최고 점수를 가진 자동차 이름만 우승자로 반환한다")
    void getWinners_returnsCarsWithHighestScore() {
        Car car1 = new Car.Builder().name("하하").score(3).build();
        Car car2 = new Car.Builder().name("호호").score(1).build();
        Car car3 = new Car.Builder().name("히히").score(3).build();

        List<Car> carList = List.of(car1, car2, car3);
        Cars cars = new Cars.Builder().cars(carList).build();

        List<String> winners = cars.getWinners();

        assertThat(winners).containsExactlyInAnyOrder("하하", "히히");
    }

    @Test
    @DisplayName("게임 플레이 횟수만큼 스냅샷이 생성된다")
    void gamePlay_createsSnapshotsForEachRound() {
        List<Car> carList = List.of(new Car.Builder().name("하하").build(), new Car.Builder().name("호호").build());
        Cars cars = new Cars.Builder().cars(carList).build();

        List<List<Car>> snapshots = cars.gamePlay(5);

        assertThat(snapshots).hasSize(5);
        assertThat(snapshots.getFirst()).hasSize(2);
    }

    @Test
    @DisplayName("게임 횟수가 유효 범위를 벗어나면 예외가 발생한다")
    void gamePlay_throwsException_whenPlayCountInvalid() {
        List<Car> carList = List.of(new Car.Builder().name("하하").build());
        Cars cars = new Cars.Builder().cars(carList).build();

        // when & then
        assertThatThrownBy(() -> cars.gamePlay(600)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("snapshot은 깊은 복사된 자동차 리스트를 반환한다")
    void snapshot_returnsDeepCopiedList() {
        Car car1 = new Car.Builder().name("하하").score(2).build();
        Car car2 = new Car.Builder().name("호호").score(1).build();
        Cars cars = new Cars.Builder().cars(List.of(car1, car2)).build();

        List<List<Car>> snapshots = cars.gamePlay(1);
        List<Car> snap = snapshots.getFirst();

        assertThat(snap.getFirst().getName()).isEqualTo(car1.getName());
        assertThat(snap.getFirst().getScore()).isEqualTo(car1.getScore());
        assertThat(snap.getFirst()).isNotSameAs(car1);
    }
}
