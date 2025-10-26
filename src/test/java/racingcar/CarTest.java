package racingcar;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {

    @Test
    void 입력된_자동차_이름을_리스트로_변환() {
        // Given
        String fakeInput = "pobi,woni";

        //When
        InputParser inputParser = new InputParser();
        List<String> carNames = inputParser.parserCarNames(fakeInput);

        //Then
        assertThat(carNames).contains("woni");
        assertThat(carNames).contains("pobi");

        System.out.println(carNames.get(1));
    }

    @Test
    void 자동차_이름_리스트를_Car_객체_리스트로_변환() {
        // Given
        List<String> carNames = Arrays.asList("pobi", "woni");

        // When
        InputParser inputParser = new InputParser();
        List<Car> Cars = inputParser.saveCars(carNames);

        // Then
        assertThat(Cars).hasSize(2);

        assertThat(Cars)
                .extracting(Car::getName)
                .containsExactly("pobi","woni");
    }

    @Test
    void 무작위_숫자_값_추출() {
        // Given
        int startRandomNumber = 0;
        int endRandomNumber = 9;
        RandomNumbers randomNumbers = new RandomNumbers();

        // When
        int number = randomNumbers.getRandomNumber();
        assertThat(number).isBetween(startRandomNumber,endRandomNumber);
    }

    @Test
    void 자동차_전진_멈춤_기능_테스트() {
        // Given
        int randomNumber = 5;
        Car car1 = new Car("pobi");

        // When
        car1.moveIfPossible(randomNumber);

        // Then
        assertThat(car1.getPosition()).isEqualTo(1);
    }
}
