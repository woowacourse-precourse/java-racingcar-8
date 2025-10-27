package racingcar.racing;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RacingTest {
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUpStreams() {
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    void 단독_우승자_테스트() throws Exception {
        Car car1 = Car.createCar("pobi");
        Car car2 = Car.createCar("woni");
        setCarStatus(car1, 5);
        setCarStatus(car2, 3);

        Racing racing = new Racing(List.of(car1, car2), 0);
        racing.start();

        String output = outputStream.toString();
        assertThat(output).contains("최종 우승자 : pobi");
        assertThat(output).doesNotContain("woni");
    }

    @Test
    void 공동_우승자_2명_테스트() throws Exception {
        Car car1 = Car.createCar("pobi");
        Car car2 = Car.createCar("jun");
        Car car3 = Car.createCar("woni");
        setCarStatus(car1, 5);
        setCarStatus(car2, 5);
        setCarStatus(car3, 3);

        Racing racing = new Racing(List.of(car1, car2, car3), 0);
        racing.start();

        String output = outputStream.toString();
        assertThat(output).contains("최종 우승자 : pobi, jun");
    }

    @Test
    void 공동_우승자_3명_테스트() throws Exception {
        Car car1 = Car.createCar("pobi");
        Car car2 = Car.createCar("jun");
        Car car3 = Car.createCar("woni");
        setCarStatus(car1, 5);
        setCarStatus(car2, 5);
        setCarStatus(car3, 5);

        Racing racing = new Racing(List.of(car1, car2, car3), 0);
        racing.start();

        String output = outputStream.toString();
        assertThat(output).contains("최종 우승자 : pobi, jun, woni");
    }

    private void setCarStatus(Car car, int status) throws Exception {
        Field statusField = Car.class.getDeclaredField("status");
        statusField.setAccessible(true);
        statusField.setInt(car, status);
    }
}
