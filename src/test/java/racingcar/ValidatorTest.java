package racingcar;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import org.junit.jupiter.api.Test;

public class ValidatorTest {

    @Test
    public void validCarTest() {
        String cars = "woni,pobi";
        assertThatCode(() -> Validator.isCorrectCars(cars)).doesNotThrowAnyException();

    }

    @Test
    public void invalidCarTest() {
        String noCars = "";
        assertThatThrownBy(() -> Validator.isCorrectCars(noCars)).isInstanceOf(IllegalArgumentException.class);

        String over5lengthCars = "asdfqwer,asdf,";
        assertThatThrownBy(() -> Validator.isCorrectCars(over5lengthCars)).isInstanceOf(IllegalArgumentException.class);

        String carsWithSpaces = "pobi, woni, jun";
        assertThatThrownBy(() -> Validator.isCorrectCars(carsWithSpaces)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    public void validTimesTest() {
        String times = "4";
        assertThatCode(() -> Validator.isCorrectTimes(times)).doesNotThrowAnyException();
    }

    @Test
    public void invalidTimesTest() {
        String noTimes = "";
        assertThatThrownBy(() -> Validator.isCorrectTimes(noTimes)).isInstanceOf(IllegalArgumentException.class);

        String notNumber = "a";
        assertThatThrownBy(() -> Validator.isCorrectTimes(notNumber)).isInstanceOf(IllegalArgumentException.class);


    }
}
