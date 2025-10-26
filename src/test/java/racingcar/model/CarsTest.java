package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.generator.RandomNumberGenerator;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

class CarsTest {

    private static Car createCar(RandomNumberGenerator randomNumberGenerator, final String name) {
        return new Car(randomNumberGenerator, name);
    }

    private static Cars createCars(final String names) {
        return new Cars(names);
    }

    @DisplayName("생성자에 유효한 입력값(모든 자동차의 이름 문자열)을 입력하면 Cars 인스턴스가 생성된다.")
    @Test
    void givenAllCarNames_whenCreateCars_thenSuccess() {
        //Given
        final String carNames = "a,b,c";

        //When & Then
        assertThatCode(() -> createCars(carNames))
            .doesNotThrowAnyException();
    }

    @DisplayName("유효한 인자값(모든 자동차의 이름 문자열)이 들어오면 구분자를 기준으로 각 이름 별 Car 객체를 생성한 후 리스트로 반환한다.")
    @Test
    void given_when_then() {
        //Given
        final String carNames = "a,b,c";

        //When
        final Cars cars = createCars(carNames);

        //Then
        assertThat(cars.getValue().size()).isEqualTo(3);
    }

    @DisplayName("모든 자동차가 이동 규칙에 따라 움직인다.")
    @Test
    void whenRequestMove_thenMoveRandomCars() {
        //Given
        final Cars cars = new Cars(List.of(
            createCar((minRandomNumber, maxRandomNumber) -> 6, "car1"),
            createCar((minRandomNumber, maxRandomNumber) -> 3, "car2"),
            createCar((minRandomNumber, maxRandomNumber) -> 1, "car3")
        ));

        //When
        cars.move();
        final List<Car> carsValue = cars.getValue();

        // Then
        assertThat(carsValue.get(0).getPosition()).isEqualTo(1);
        assertThat(carsValue.get(1).getPosition()).isEqualTo(0);
        assertThat(carsValue.get(2).getPosition()).isEqualTo(0);
    }

    @DisplayName("자동차들 중 position 값이 가장 큰 자동차가 반환된다. (우승자가 한 명인 경우)")
    @Test
    void whenJudgeWinner_thenReturnWinner() {
        //Given
        final Cars cars = new Cars(List.of(
            createCar((minRandomNumber, maxRandomNumber) -> 6, "car1"),
            createCar((minRandomNumber, maxRandomNumber) -> 3, "car2"),
            createCar((minRandomNumber, maxRandomNumber) -> 1, "car3")
        ));

        //When
        cars.move();
        final List<Car> expectation = List.of(cars.getValue().get(0));

        final List<Car> winner = cars.judgeWinners();

        //Then
        assertThat(winner).isEqualTo(expectation);
    }

    @DisplayName("자동차들 중 position 값이 가장 큰 자동차가 반환된다. (우승자가 두 명 이상인 경우)")
    @Test
    void whenJudgeWinners_thenReturnWinners() {
        //Given
        final Cars cars = new Cars(List.of(
            createCar((minRandomNumber, maxRandomNumber) -> 9, "car1"),
            createCar((minRandomNumber, maxRandomNumber) -> 6, "car2"),
            createCar((minRandomNumber, maxRandomNumber) -> 1, "car3")
        ));

        //When
        cars.move();
        final List<Car> expectation = List.of(
            cars.getValue().get(0),
            cars.getValue().get(1)
        );

        final List<Car> winner = cars.judgeWinners();

        //Then
        assertThat(winner).isEqualTo(expectation);
    }
}