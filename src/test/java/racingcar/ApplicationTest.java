package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.controller.RacingController;
import racingcar.domain.Cars;
import racingcar.domain.RacingGame;
import racingcar.domain.Winner;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    void 기능_테스트() {
        assertRandomNumberInRangeTest(
            () -> {
                run("pobi,woni", "1");
                assertThat(output()).contains("pobi : -", "woni : ", "최종 우승자 : pobi");
            },
            MOVING_FORWARD, STOP
        );
    }

    @Test
    void 예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("pobi,javaji", "1"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("쉼표로 구분된 자동차 이름들로 Cars 객체를 생성")
    void createCarsFromString() {
        Cars cars = Cars.from("pobi,woni,jun");

        assertThat(cars.getCars()).hasSize(3);
        assertThat(cars.getCars().get(0).getCarName()).isEqualTo("pobi");
        assertThat(cars.getCars().get(1).getCarName()).isEqualTo("woni");
        assertThat(cars.getCars().get(2).getCarName()).isEqualTo("jun");
    }

    @Test
    @DisplayName("빈 자동차 이름은 예외")
    void emptyCarName() {
        assertThatThrownBy(() -> Cars.validateCarName(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"pobi12", "woni123", "jun1234"})
    @DisplayName("5자를 초과하는 자동차 이름은 예외")
    void invalidCarNameLength(String carName) {
        assertThatThrownBy(() -> Cars.from(carName))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("최대 위치값을 정확히 반환")
    void getMaxPosition() {
        Cars cars = Cars.from("pobi,woni,jun");
        cars.getCars().get(0).addPosition();
        cars.getCars().get(0).addPosition();
        cars.getCars().get(1).addPosition();

        assertThat(cars.getMaxPosition(cars)).isEqualTo(2);
    }

    @Test
    @DisplayName("우승자가 한 명일 때 우승자 이름을 반환")
    void decideSingleWinner() {
        Cars cars = Cars.from("pobi,woni,jun");
        cars.getCars().get(0).addPosition();
        cars.getCars().get(0).addPosition();
        cars.getCars().get(1).addPosition();

        String winners = Winner.decideWinners(cars);

        assertThat(winners).isEqualTo("pobi");
    }

    @Test
    @DisplayName("우승자가 여러 명일 때 쉼표로 구분하여 반환")
    void decideMultipleWinners() {
        Cars cars = Cars.from("pobi,woni,jun");
        cars.getCars().get(0).addPosition();
        cars.getCars().get(0).addPosition();
        cars.getCars().get(1).addPosition();
        cars.getCars().get(1).addPosition();

        String winners = Winner.decideWinners(cars);

        assertThat(winners).isEqualTo("pobi,woni");
    }

    @Test
    @DisplayName("4 이상일 때 전진")
    void shouldMoveWhenValueIsAbove4() {
        RacingGame racingGame = new RacingGame() {
            @Override
            public int randomValue() {
                return 4;
            }
        };

        assertThat(racingGame.shouldMove()).isTrue();
    }

    @Test
    @DisplayName("3 이하일 때 정지")
    void shouldStopWhenValueIsBelow4() {
        RacingGame racingGame = new RacingGame() {
            @Override
            public int randomValue() {
                return 3;
            }
        };

        assertThat(racingGame.shouldMove()).isFalse();
    }

    @Test
    @DisplayName("우승자 발표")
    void announceWinner() {
        RacingController controller = new RacingController();
        Cars cars = Cars.from("pobi,woni");
        cars.getCars().get(0).addPosition();

        controller.announceWinner(cars);

        assertThat(cars.getMaxPosition(cars)).isEqualTo(1);
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
