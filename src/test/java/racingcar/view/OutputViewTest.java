package racingcar.view;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.CarDto;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class OutputViewTest {

    private final OutputView outputView = new OutputView();

    private final PrintStream standardOut = System.out;

    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();

    @BeforeEach
    void before() {
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @AfterEach
    void after() {
        System.setOut(standardOut);
    }

    @DisplayName("경기 진행 중 이동 거리 출력")
    @Test
    void racing_middle_result() {
        // given
        CarDto carDto1 = new CarDto("car1", 10, true);
        CarDto carDto2 = new CarDto("car2", 5, false);
        CarDto carDto3 = new CarDto("car3", 10, false);
        List<CarDto> carDtos = List.of(carDto1, carDto2, carDto3);

        // when
        outputView.moveResult(carDtos);
        String result =
                """
                car1 : ----------
                car2 : -----
                car3 : ----------
                """;

        // then
        assertThat(outputStreamCaptor.toString()).isEqualTo(result);
    }

    @DisplayName("우승자가 2명 이상인 경우")
    @Test
    void winner_2_or_more_success() {
        // given
        CarDto carDto1 = new CarDto("car1", 10, true);
        CarDto carDto2 = new CarDto("car2", 10, true);
        CarDto carDto3 = new CarDto("car3", 10, true);
        List<CarDto> carDtos = List.of(carDto1, carDto2, carDto3);

        // when
        outputView.winner(carDtos);
        String result =
                """
                최종 우승자 : car1,car2,car3
                """;

        // then
        assertThat(outputStreamCaptor.toString()).isEqualTo(result);
    }

    @DisplayName("우승자가 1명인 경우")
    @Test
    void winner_one_success() {
        // given
        CarDto carDto1 = new CarDto("car1", 10, true);
        CarDto carDto2 = new CarDto("car2", 9, false);
        CarDto carDto3 = new CarDto("car3", 8, false);
        List<CarDto> carDtos = List.of(carDto1, carDto2, carDto3);

        // when
        outputView.winner(carDtos);
        String result =
                """
                최종 우승자 : car1
                """;

        // then
        assertThat(outputStreamCaptor.toString()).isEqualTo(result);
    }

}