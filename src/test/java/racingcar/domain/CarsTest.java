package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.constant.ErrorMessage.INVALID_CAR_NAME_DUPLICATE;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

@DisplayName("Cars 테스트")
class CarsTest {

    @Nested
    @DisplayName("생성 시 검증 테스트")
    class ValidationTest {

        @ParameterizedTest
        @MethodSource("중복된_자동차_리스트")
        void 똑같은_이름을_가진_자동차가_있으면_예외가_발생한다(List<Car> cars) {
            // act & assert
            assertThatThrownBy(() -> Cars.of(cars))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(INVALID_CAR_NAME_DUPLICATE.getMessage());
        }

        static Stream<List<Car>> 중복된_자동차_리스트() {
            return Stream.of(
                    List.of(
                            Car.of(CarName.of("pobi")),
                            Car.of(CarName.of("  pobi  ")),
                            Car.of(CarName.of("jun"))
                    ),
                    List.of(
                            Car.of(CarName.of("pobi")),
                            Car.of(CarName.of("pobi")),
                            Car.of(CarName.of("jun"))
                    ),
                    List.of(
                            Car.of(CarName.of("pobi")),
                            Car.of(CarName.of("pobi ")),
                            Car.of(CarName.of(" jun")),
                            Car.of(CarName.of("jun"))
                    )
            );
        }

        @Test
        void 똑같은_이름을_가진_자동차가_없으면_예외가_발생하지_않는다() {
            // arrange
            List<Car> cars = List.of(
                    Car.of(CarName.of("pobi")),
                    Car.of(CarName.of("woni")),
                    Car.of(CarName.of("jun"))
            );

            // act & assert
            assertThatCode(() -> Cars.of(cars))
                    .doesNotThrowAnyException();
        }
    }

    @Nested
    @DisplayName("우승자 판별 테스트")
    class WinnerTest {

        private Car pobi;
        private Car jun;
        private Car woni;

        @BeforeEach
        void setUp() {
            pobi = Car.of(CarName.of("pobi"));
            jun = Car.of(CarName.of("jun"));
            woni = Car.of(CarName.of("woni"));
        }

        @Test
        void 단일_우승자_테스트() {
            // arrange
            pobi.move(5);
            pobi.move(9);

            Cars cars = Cars.of(List.of(pobi, jun, woni));

            // act
            List<Car> winners = cars.findWinners();

            // assert
            assertThat(winners)
                    .containsExactly(pobi)
                    .hasSize(1);
        }

        @Test
        void 공동_우승자_테스트() {
            // arrange
            pobi.move(4);
            jun.move(9);

            Cars cars = Cars.of(List.of(pobi, jun, woni));

            // act
            List<Car> winners = cars.findWinners();

            // assert
            assertThat(winners)
                    .containsExactlyInAnyOrder(pobi, jun)
                    .hasSize(2);
        }
    }
}
