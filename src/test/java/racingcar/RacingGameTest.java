package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import org.junit.jupiter.api.Test;

public class RacingGameTest {
    private Car createCar(String name, int position) {
        Car car = new Car(name);
        for (int i = 0; i < position; i++) {
            car.move();
        }
        return car;
    }

    private void invokePrintPosition(List<Car> cars) {
        try {
            var method = RacingGame.class.getDeclaredMethod("printPosition", List.class);
            method.setAccessible(true);
            method.invoke(null, cars);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void 자동차_위치에_따라_거리를_출력() {
        // given
        List<Car> cars = List.of(
                createCar("pobi", 1),
                createCar("woni", 0),
                createCar("jun", 2)
        );

        // System.out 출력을 캡처하기 위한 준비
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        // when
        invokePrintPosition(cars);

        // then
        String expected = String.join(System.lineSeparator(),
                "pobi : -",
                "woni : ",
                "jun : --",
                "\n"
        );
        assertThat(output.toString()).isEqualTo(expected);
    }

    @Test
    void 가장_멀리_간_자동차를_리스트로_반환() {
        // given
        List<Car> cars = List.of(
                createCar("pobi", 3),
                createCar("woni", 2),
                createCar("jun", 3)
        );

        // when
        List<Car> winners = RacingGame.findWinners(cars);

        // then
        assertThat(winners)
                .extracting(Car::getName)
                .containsExactlyInAnyOrder("pobi", "jun"); // 순서는 중요하지 않음
    }
}
