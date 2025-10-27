package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarsTest {

    @Test
    @DisplayName("여러 대의 자동차를 생성한다")
    void createCars() {
        List<String> names = Arrays.asList("pobi", "woni", "jun");

        Cars cars = new Cars(names);

        assertThat(cars.getCars()).hasSize(3);
    }

    @Test
    @DisplayName("자동차 이름이 없으면 예외가 발생한다")
    void validateEmptyNames() {
        List<String> names = Collections.emptyList();

        assertThatThrownBy(() -> new Cars(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1개 이상");
    }

    @Test
    @DisplayName("모든 자동차가 랜덤 값에 따라 이동한다")
    void moveAll() {
        List<String> names = Arrays.asList("pobi", "woni", "jun");
        Cars cars = new Cars(names);
        List<Integer> randomValues = Arrays.asList(5, 3, 7);

        cars.moveAll(randomValues);

        assertThat(cars.getCars().get(0).getPosition()).isEqualTo(1);
        assertThat(cars.getCars().get(1).getPosition()).isEqualTo(0);
        assertThat(cars.getCars().get(2).getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("랜덤 값의 개수가 자동차 수와 다르면 예외가 발생한다")
    void validateRandomValuesSize() {
        List<String> names = Arrays.asList("pobi", "woni", "jun");
        Cars cars = new Cars(names);
        List<Integer> randomValues = Arrays.asList(5, 3);  // 2개만!

        assertThatThrownBy(() -> cars.moveAll(randomValues))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("일치하지 않습니다");
    }

    @Test
    @DisplayName("최대 이동 거리를 반환한다")
    void getMaxPosition() {
        List<String> names = Arrays.asList("pobi", "woni", "jun");
        Cars cars = new Cars(names);
        cars.moveAll(Arrays.asList(5, 3, 7));
        cars.moveAll(Arrays.asList(6, 8, 2));

        assertThat(cars.getMaxPosition()).isEqualTo(2);
    }

    @Test
    @DisplayName("우승자를 반환한다 - 단독 우승")
    void getSingleWinner() {
        List<String> names = Arrays.asList("pobi", "woni", "jun");
        Cars cars = new Cars(names);
        cars.moveAll(Arrays.asList(5, 3, 3));

        List<String> winners = cars.getWinners();

        assertThat(winners).containsExactly("pobi");
    }

    @Test
    @DisplayName("우승자를 반환한다 - 공동 우승")
    void getMultipleWinners() {
        List<String> names = Arrays.asList("pobi", "woni", "jun");
        Cars cars = new Cars(names);
        cars.moveAll(Arrays.asList(5, 5, 3));

        List<String> winners = cars.getWinners();

        assertThat(winners).containsExactly("pobi", "woni");
    }

    @Test
    @DisplayName("모든 자동차가 이동하지 않으면 모두 우승자")
    void allWinnersWhenNoMove() {
        List<String> names = Arrays.asList("pobi", "woni", "jun");
        Cars cars = new Cars(names);
        cars.moveAll(Arrays.asList(0, 0, 0));

        List<String> winners = cars.getWinners();

        assertThat(winners).hasSize(3);
        assertThat(winners).containsExactly("pobi", "woni", "jun");
    }
}