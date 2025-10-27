package racingcar.client.converter;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.assertj.core.groups.Tuple;
import org.junit.jupiter.api.Test;
import racingcar.dto.RacingCars;
import racingcar.entity.RacingCar;

class StringToRacingCarsConverterTest {

    StringToRacingCarsConverter converter = new StringToRacingCarsConverter();

    @Test
    void 입력이_정상적인_경우_정상적으로_RacingCars로_변환함(){
        // given
        String delimiter = ",";
        StringBuilder input = new StringBuilder("name1").append(delimiter)
            .append("name2").append(delimiter)
            .append("name3").append(delimiter);

        // when
        RacingCars result = converter.convert(input.toString());

        // then
        assertThat(result.value()).hasSize(3)
            .extracting(RacingCar::getName, RacingCar::getMoveCount)
            .containsExactly(
                Tuple.tuple("name1", 0),
                Tuple.tuple("name2", 0),
                Tuple.tuple("name3", 0)
            );
    }

    @Test
    void 빈_입력이_들어올_경우_정상적으로_IllegalArgumentException_발생(){
        // given
        String input = " ";

        // when & then
        assertThatThrownBy(() -> converter.convert(input))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 중복된_이름이_존재할_경우_정상적으로_IllegalArgumentException_발생(){
        // given
        String delimiter = ",";
        StringBuilder input = new StringBuilder("name1").append(delimiter)
            .append("name1").append(delimiter);

        // when & then
        assertThatThrownBy(() -> converter.convert(input.toString()))
            .isInstanceOf(IllegalArgumentException.class);
    }
}