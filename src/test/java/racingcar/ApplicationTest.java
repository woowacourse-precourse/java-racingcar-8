package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;
import racingcar.model.RacingGame;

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

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

    @Test
    void 자동차_이름이_5자를_초과하면_예외가_발생한다() {
        assertThatThrownBy(() -> new Car("abcdef"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 랜덤값이_4이상이면_전진한다() {
        Car car = new Car("pobi");
        car.move(4);
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    void 랜덤값이_3이하이면_정지한다() {
        Car car = new Car("pobi");
        car.move(3);
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    void playRound_호출시_모든_자동차가_이동한다() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");

        List<Car> cars = List.of(car1, car2);
        RacingGame game = new RacingGame(cars);

        game.playRound();

        assertThat(car1.getPosition()).isBetween(0, 1);
    }

    @Test
    void 우승자를_계산한다() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");

        car1.move(4);
        car2.move(5);
        car1.move(5);

        List<Car> cars = List.of(car1, car2);
        RacingGame game = new RacingGame(cars);

        assertThat(game.getWinners()).containsExactly("pobi");
    }

    @Test
    void 공동우승자를_모두_계산한다() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");

        car1.move(5);
        car2.move(5);

        List<Car> cars = List.of(car1, car2);
        RacingGame game = new RacingGame(cars);

        assertThat(game.getWinners()).containsExactlyInAnyOrder("pobi", "woni");
    }

    @Test
    void 자동차_이름이_비어있으면_예외가_발생한다() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(" "))
                        .isInstanceOf(IllegalArgumentException.class));
    }

    @Test
    void 시도_회수가_양의_정수가_아니거나_숫자가_아니면_예외가_발생한다() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "0"))
                        .isInstanceOf(IllegalArgumentException.class));

        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "-3"))
                        .isInstanceOf(IllegalArgumentException.class));

        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni", "three"))
                        .isInstanceOf(IllegalArgumentException.class));
    }
}
