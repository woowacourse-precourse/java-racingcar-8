package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.domain.Car;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarTest extends NsTest {

    @Test
    @DisplayName("자동차 생성 - 성공")
    void racingCar_Success() {
        assertSimpleTest(() -> {
            // given
            String name = "pobi";

            // when
            Car car = new Car(name);

            // then
            assertThat(car.getName()).isEqualTo(name);
            assertThat(car.getPosition()).isZero();
        });
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외 발생")
    void racingCar_NameLengthExceeded_ThrowsException() {
        assertSimpleTest(() -> {
            // given
            String longName = "longname";

            // when & then
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> new Car(longName))
                    .withMessage("5자 이상의 자동차 이름을 입력해주세요.");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   "})
    @DisplayName("자동차 이름이 비어있거나 공백만 있으면 예외 발생")
    void racingCar_NameIsBlank_ThrowsException(String blankName) {
        assertSimpleTest(() -> {
            // when & then
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> new Car(blankName))
                    .withMessage("잘못된 입력입니다. 자동차 이름을 적어주세요.");
        });
    }

    @Test
    @DisplayName("자동차 이름이 null이면 예외 발생")
    void racingCar_NameIsNull_ThrowsException() {
        assertSimpleTest(() -> {
            // when & then
            assertThatIllegalArgumentException()
                    .isThrownBy(() -> new Car(null))
                    .withMessage("잘못된 입력입니다. 자동차 이름을 적어주세요.");
        });
    }

    @Test
    @DisplayName("자동차 이름의 앞뒤 공백 제거")
    void racingCar_NameTrimmed() {
        assertSimpleTest(() -> {
            // given
            String nameWithSpaces = "  pobi  ";

            // when
            Car car = new Car(nameWithSpaces);

            // then
            assertThat(car.getName()).isEqualTo("pobi");
        });
    }

    @Test
    @DisplayName(" 랜덤 값이 4 이상이면 전진")
    void move_Forward_WhenRandomIs4OrMore() {
        assertRandomNumberInRangeTest(
                () -> {
                    Car car = new Car("test");
                    car.move();
                    assertThat(car.getPosition()).isEqualTo(1);
                },
                4 // 4 이상
        );
    }

    @Test
    @DisplayName("랜덤 값이 3 이하이면 정지")
    void move_Stop_WhenRandomIs3OrLess() {
        assertRandomNumberInRangeTest(
                () -> {
                    Car car = new Car("test");
                    car.move();
                    assertThat(car.getPosition()).isZero();
                },
                3 // 3 이하
        );
    }

    @Override
    protected void runMain() {
    }
}

