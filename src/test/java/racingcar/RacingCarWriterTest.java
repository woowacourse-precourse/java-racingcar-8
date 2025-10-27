package racingcar;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.io.RacingCarWriter;
import racingcar.model.Car;
import racingcar.utils.FixedNumberGenerator;
import racingcar.utils.NumberGenerator;

public class RacingCarWriterTest {

    private final RacingCarWriter racingCarWriter = new RacingCarWriter();
    private ByteArrayOutputStream outputMessage;
    private final PrintStream standardOut = System.out;
    private final NumberGenerator generator = new FixedNumberGenerator();

    @BeforeEach
    void setUpStreams() {
        outputMessage = new ByteArrayOutputStream(); // OutputStream 생성
        System.setOut(new PrintStream(outputMessage)); // 생성한 OutputStream 으로 설정
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(standardOut); // 테스트 후 원래의 표준 출력으로 복원
    }

    @Test
    void 출력_시작_메시지_테스트() {
        // given
        String expected = "실행 결과" + System.lineSeparator();

        // when
        racingCarWriter.startOutput();

        // then
        assertThat(outputMessage.toString()).isEqualTo(expected);
    }

        @Test
        void 중간_결과_출력_테스트() {
            // given
            Car pobi = new Car("pobi", generator);
            pobi.move();
            pobi.move();
            Car woni = new Car("woni", generator);
            woni.move();
            List<Car> currentResult = Arrays.asList(pobi, woni);

            // 예상 출력
            String expected = "pobi : --" + System.lineSeparator()
                    + "woni : -" + System.lineSeparator()
                    + System.lineSeparator();

            // when
            racingCarWriter.currentResults(currentResult);

            // then
            assertThat(outputMessage.toString()).isEqualTo(expected);
        }

    @Test
    void 최종_결과_단일_우승자_출력_테스트() {
        // given
        Car pobi = new Car("pobi", generator);
        pobi.move(); pobi.move();
        Car woni = new Car("woni", generator);
        woni.move();
        List<Car> result = Arrays.asList(pobi, woni);

        String expected = "최종 우승자 : pobi" + System.lineSeparator();

        // when
        racingCarWriter.winnerWrite(result);

        // then
        assertThat(outputMessage.toString()).isEqualTo(expected);
    }

    @Test
    void 최종_결과_공동_우승자_출력_테스트() {
        //given
        Car pobi = new Car("pobi", generator);
        pobi.move();
        pobi.move();

        Car woni = new Car("woni", generator);
        woni.move();
        woni.move();
        List<Car> result = Arrays.asList(pobi, woni);

        String expected = "최종 우승자 : pobi, woni" + System.lineSeparator();

        //when
        racingCarWriter.winnerWrite(result);
        assertThat(outputMessage.toString()).isEqualTo(expected);
    }

    @Test
    void 빈_리스트_출력_테스트() {
        // given
        List<Car> result = Collections.emptyList();

        // 예상 출력: "최종 우승자 : " + 개행
        String expected = "최종 우승자 : " + System.lineSeparator();

        // when
        racingCarWriter.winnerWrite(result);

        // then
        assertThat(outputMessage.toString()).isEqualTo(expected);
    }
}
