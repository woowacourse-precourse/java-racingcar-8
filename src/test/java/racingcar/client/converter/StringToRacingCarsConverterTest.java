package racingcar.client.converter;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.assertj.core.groups.Tuple;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.dto.RacingCars;
import racingcar.entity.RacingCar;

class StringToRacingCarsConverterTest {

    StringToRacingCarsConverter converter = new StringToRacingCarsConverter();

    @DisplayName("입력이 정상적인 경우 정상적으로 RacingCars 로 변환함")
    @Test
    void convertWhenNormalCase(){
        // given
        String delimiter = ",";
        StringBuilder input = new StringBuilder("name1").append(delimiter)
            .append("name2").append(delimiter)
            .append("name3").append(delimiter);

        // when
        RacingCars result = converter.convert(input.toString());

        // then
        assertThat(result.racingCars()).hasSize(3)
            .extracting(RacingCar::getName, RacingCar::getMoveCount)
            .containsExactly(
                Tuple.tuple("name1", 0),
                Tuple.tuple("name2", 0),
                Tuple.tuple("name3", 0)
            );
    }

    @DisplayName("빈 입력이 들어올 경우 정상적으로 IllegalArgumentException 반생")
    @Test
    void convertWhenEmptyString(){
        // given
        String input = " ";

        // when & then
        assertThatThrownBy(() -> converter.convert(input))
            .isInstanceOf(IllegalArgumentException.class);
    }
}