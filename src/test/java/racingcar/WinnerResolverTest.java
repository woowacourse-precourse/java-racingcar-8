package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.WinnerResolver;

import static org.assertj.core.api.Assertions.*;

class WinnerResolverTest {

    @Test
    @DisplayName("가장 멀리 간 자동차 한 대만 있는 경우 단독 우승자 한 명만 반환한다")
    void singleWinner() {
        Car car1 = new Car("car1");
        Car car2 = new Car("car2");
        Car car3 = new Car("car3");

        car1.move(true);
        car1.move(true);
        car1.move(true);

        car2.move(true);

        car3.move(true);
        car3.move(true);

        Cars cars = new Cars(Arrays.asList(car1, car2, car3));
        WinnerResolver resolver = new WinnerResolver();

        List<String> winners = resolver.resolveWinners(cars);

        assertThat(winners).containsExactly("car1");
    }

    @Test
    @DisplayName("가장 멀리 간 자동차가 여러 대라면 공동 우승자들을 모두 반환한다 (입력 순서 유지)")
    void multipleWinners_keepOrder() {
        Car car1 = new Car("car1");
        Car car2 = new Car("car2");
        Car car3 = new Car("car3");

        car1.move(true);
        car1.move(true);
        car1.move(true);

        car2.move(true);
        car2.move(true);
        car2.move(true);

        car3.move(true);

        Cars cars = new Cars(Arrays.asList(car1, car2, car3));
        WinnerResolver resolver = new WinnerResolver();

        List<String> winners = resolver.resolveWinners(cars);

        assertThat(winners).containsExactly("car1", "car2");
    }

    @Test
    @DisplayName("모든 자동차가 같은 위치라면 모두가 우승자다 (순서 유지)")
    void allTie_everyoneWins() {
        Car car1 = new Car("car1");
        Car car2 = new Car("car2");
        Car car3 = new Car("car3");

        car1.move(true);
        car1.move(true);

        car2.move(true);
        car2.move(true);

        car3.move(true);
        car3.move(true);

        Cars cars = new Cars(Arrays.asList(car1, car2, car3));
        WinnerResolver resolver = new WinnerResolver();

        List<String> winners = resolver.resolveWinners(cars);

        assertThat(winners).containsExactly("car1", "car2", "car3");
    }

    @Test
    @DisplayName("우승자 목록은 입력된 자동차 순서를 유지해야 한다")
    void keepOriginalOrder() {
        Car alpha = new Car("alpha");
        Car beta = new Car("beta");
        Car gamma = new Car("gamma");

        alpha.move(true);
        alpha.move(true);

        beta.move(true);
        beta.move(true);
        beta.move(true);
        beta.move(true);
        beta.move(true);

        gamma.move(true);
        gamma.move(true);
        gamma.move(true);
        gamma.move(true);
        gamma.move(true);

        Cars cars = new Cars(Arrays.asList(alpha, beta, gamma));
        WinnerResolver resolver = new WinnerResolver();

        List<String> winners = resolver.resolveWinners(cars);

        assertThat(winners).containsExactly("beta", "gamma");
    }
}
