package racingcar;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Cars;
import racingcar.domain.Car;

class CarsTest extends NsTest {

    @Test
    @DisplayName("자동차들 생성 - 성공")
    void racingCars_Success() {
        assertSimpleTest(() -> {
            // given
            String namesInput = "pobi,crong,honux";

            // when
            Cars cars = new Cars(namesInput);

            // then
            assertThat(cars.getCars().size()).isEqualTo(3);

            List<String> names = cars.getCars().stream()
                    .map(Car::getName)
                    .collect(Collectors.toList());
            assertThat(names.get(0)).isEqualTo("pobi");
            assertThat(names.get(1)).isEqualTo("crong");
            assertThat(names.get(2)).isEqualTo("honux");
        });
    }

    @Test
    @DisplayName("자동차 이름 쉼표(,) 구분 및 공백 제거")
    void racingCars_SplitAndTrim() {
        assertSimpleTest(() -> {
            // given
            String namesInput = " pobi , crong,honux ";

            // when
            Cars cars = new Cars(namesInput);

            // then
            assertThat(cars.getCars().size()).isEqualTo(3);

            List<String> names = cars.getCars().stream()
                    .map(Car::getName)
                    .collect(Collectors.toList());
            assertThat(names.get(0)).isEqualTo("pobi");
            assertThat(names.get(1)).isEqualTo("crong");
            assertThat(names.get(2)).isEqualTo("honux");
        });
    }

    @Test
    @DisplayName("자동차 이름이 중복되면 예외 발생")
    void racingCars_DuplicateNames_ThrowsException() {
        assertSimpleTest(() -> {
            // given
            String namesInput = "pobi,pobi,crong";

            // when & then
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> new Cars(namesInput))
                    .withMessage("중복된 자동차 이름입니다.");
        });
    }

    @Test
    @DisplayName("자동차 이름이 공백 제거 후 중복되면 예외 발생")
    void racingCars_DuplicateNamesAfterTrim_ThrowsException() {
        assertSimpleTest(() -> {
            // given
            String namesInput = " pobi ,pobi, crong";

            // when & then
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> new Cars(namesInput))
                    .withMessage("중복된 자동차 이름입니다.");
        });
    }

    @Test
    @DisplayName("모든 차가 움직이는 경우")
    void allCarsMove() {
        assertRandomNumberInRangeTest(
                () -> {
                    Cars cars = new Cars("a,b,c");
                    cars.raceRound();

                    List<Integer> positions = cars.getCars().stream()
                            .map(Car::getPosition)
                            .collect(Collectors.toList());
                    assertThat(positions.get(0)).isEqualTo(1);
                    assertThat(positions.get(1)).isEqualTo(1);
                    assertThat(positions.get(2)).isEqualTo(1);
                },
                4, 5, 9 // a, b, c 순서대로 4, 5, 9 반환 (모두 전진)
        );
    }

    @Test
    @DisplayName("일부 차만 움직이는 경우")
    void someCarsMove() {
        assertRandomNumberInRangeTest(
                () -> {
                    Cars cars = new Cars("a,b,c");
                    cars.raceRound();

                    List<Integer> positions = cars.getCars().stream()
                            .map(Car::getPosition)
                            .collect(Collectors.toList());
                    assertThat(positions.get(0)).isEqualTo(1);
                    assertThat(positions.get(1)).isEqualTo(0);
                    assertThat(positions.get(2)).isEqualTo(1);
                },
                4, 3, 5 // a(전진), b(정지), c(전진)
        );
    }

    @Test
    @DisplayName("단독 우승자 찾기")
    void singleWinner() {
        assertRandomNumberInRangeTest(
                () -> {
                    Cars cars = new Cars("a,b,c");

                    // 경주 1
                    cars.raceRound();
                    // 경주 2
                    cars.raceRound();

                    List<String> winners = cars.findWinners();

                    assertThat(winners.size()).isEqualTo(1);
                    assertThat(winners.get(0)).isEqualTo("a");
                },
                // 경주 1: a(4), b(3), c(5) -> a(1), b(0), c(1)
                4, 3, 5,
                // 경주 2: a(4), b(3), c(3) -> a(2), b(0), c(1)
                4, 3, 3
        );
    }

    @Test
    @DisplayName(" 공동 우승자 찾기")
    void multipleWinners() {
        assertRandomNumberInRangeTest(
                () -> {
                    Cars cars = new Cars("a,b,c");

                    // Round 1
                    cars.raceRound();

                    List<String> winners = cars.findWinners();

                    assertThat(winners.size()).isEqualTo(2);
                    assertThat(winners.get(0)).isEqualTo("a");
                    assertThat(winners.get(1)).isEqualTo("c");
                },
                // Round 1: a(4), b(3), c(5) -> a(1), b(0), c(1)
                4, 3, 5
        );
    }

    @Test
    @DisplayName("경주 전 (모두 0)")
    void beforeRace() {
        assertSimpleTest(() -> {
            // given
            Cars cars = new Cars("a,b,c");

            // when
            List<String> winners = cars.findWinners();

            // then
            // 모두 위치가 0이므로 공동 우승
            assertThat(winners.size()).isEqualTo(3);
            assertThat(winners.get(0)).isEqualTo("a");
            assertThat(winners.get(1)).isEqualTo("b");
            assertThat(winners.get(2)).isEqualTo("c");
        });
    }

    @Override
    protected void runMain() {
    }
}
