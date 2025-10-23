package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import game.RacingGame;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.racingcar.RacingCar;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {

    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    @Test
    @DisplayName("우승자가 한 명일 때-1 (전진 1회)")
    void singleWinner1() {
        // given
        RacingCar car1 = new RacingCar("JAKE", () -> false);
        RacingCar car2 = new RacingCar("MIKE", () -> true);
        car2.move();

        RacingGame game = new RacingGame(() -> true, null, null);
        // when
        List<String> winners = game.getWinnerNames(List.of(car1, car2));
        // then
        assertThat(winners).containsExactly("MIKE");
    }

    @Test
    @DisplayName("우승자가 한 명일 때-2 (전진 2회)")
    void singleWinner2() {
        // given
        RacingCar car1 = new RacingCar("JAKE", () -> true);
        RacingCar car2 = new RacingCar("MIKE", () -> true);
        car1.move();
        car2.move();
        car2.move();

        RacingGame game = new RacingGame(() -> true, null, null);
        // when
        List<String> winners = game.getWinnerNames(List.of(car1, car2));
        // then
        assertThat(winners).containsExactly("MIKE");
    }

    @Test
    @DisplayName("우승자가 여러 명일 때-1 (모두가 전진)")
    void multipleWinner1() {
        // given
        RacingCar car1 = new RacingCar("Alice", () -> true);
        RacingCar car2 = new RacingCar("Brown", () -> true);
        RacingCar car3 = new RacingCar("Carline", () -> true);

        car1.move();
        car2.move();
        car3.move();

        RacingGame game = new RacingGame(() -> true, null, null);

        // when
        List<String> winners = game.getWinnerNames(List.of(car1, car2, car3));

        // then
        assertThat(winners).containsExactly("Alice", "Brown","Carline");
    }

    @Test
    @DisplayName("우승자가 여러 명일 때-2 (모두가 정지)")
    void multipleWinner2() {
        // given
        RacingCar car1 = new RacingCar("Hyundai", () -> false);
        RacingCar car2 = new RacingCar("Tesla", () -> false);
        RacingCar car3 = new RacingCar("Kia", () -> false);

        car1.move();
        car2.move();
        car3.move();

        RacingGame game = new RacingGame(() -> true, null, null);

        // when
        List<String> winners = game.getWinnerNames(List.of(car1, car2, car3));

        // then
        assertThat(winners).containsExactly("Hyundai", "Tesla","Kia");
    }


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

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
