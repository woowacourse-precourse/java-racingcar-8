package racingcar.parser;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.RacingCar;
import racingcar.model.SimpleRacing;
import racingcar.util.reader.dto.RacingInputDto;

class ParserTest {

    private Parser parser;

    @BeforeEach
    void setUp() {
        parser = new Parser();
    }

    @Test
    @DisplayName("유효한 입력을 받으면 SimpleRacing 객체가 생성된다.")
    void shouldReturnSimpleRacingWhenValidInputProvided() {
        // given
        RacingInputDto racingInputDto = new RacingInputDto("Pony,won,jun", "5");

        // when
        SimpleRacing result = parser.parse(racingInputDto);

        // then
        assertThat(result).isNotNull();
        assertThat(result.getRacingCarList())
                .extracting(RacingCar::getCarName)
                .containsExactly("Pony", "won", "jun");
        assertThat(result.getTotalLap()).isEqualTo(5);
    }

}
