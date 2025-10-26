package racingcar.view;

import org.junit.jupiter.api.*;
import racingcar.model.Racer;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.assertj.core.api.Assertions.*;

public class OutputTest
{
    private Output output;
    private ByteArrayOutputStream outputStream;
    private PrintStream originalOut;

    @BeforeEach
    void setUp()
    {
        output = new Output();
        outputStream = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void restoreSystemOut()
    {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("초기 입력 요구 메시지")
    void 초기_입력_요구_메시지()
    {
        output.init();
        String result = outputStream.toString().trim();
        assertThat(result).isEqualTo(Message.INIT.getMessage());
    }

    @Test
    @DisplayName("횟수 입력 요청 메시지")
    void 횟수_입력()
    {
        output.askFrequnency();
        String result = outputStream.toString().trim();
        assertThat(result).isEqualTo(Message.FREQUNENCY.getMessage());
    }

    @Test
    @DisplayName("실행 결과 출력")
    void 실행_결과_입력()
    {
        output.runResult();
        String result = outputStream.toString().trim();
        assertThat(result).isEqualTo(Message.RUNRESULT.getMessage());
    }

    @Nested
    @DisplayName("우승자 출력")
    class 우승자_출력
    {
        @Test
        @DisplayName("단독 우승자인 경우")
        void 단독_우승자인_경우()
        {
            String[] data = new String[1];

            data[0] = "pobi";

            output.printWinner(data);
            String result = outputStream.toString().trim();
            String expected = Message.WINNER.getMessage() + Message.COLON.getMessage() + "pobi";
            assertThat(result).isEqualTo(expected);
        }

        @Test
        @DisplayName("복수 우승자인 경우")
        void 복수_우승자인_경우()
        {
            String[] data = new String[3];

            data[0] = "pobi";
            data[1] = "woni";
            data[2] = "jun";

            output.printWinner(data);
            String result = outputStream.toString().trim();
            String expected = Message.WINNER.getMessage() + Message.COLON.getMessage() + "pobi,woni,jun";
            assertThat(result).isEqualTo(expected);
        }
    }



    @Test
    @DisplayName("차수별 출력")
    void 차수별_출력()
    {
        Racer[] racers = {
                new Racer("pobi"),
                new Racer("woni"),
                new Racer("jun")
        };

        racers[0].move();
        racers[0].move();
        racers[1].move();

        output.situation(racers);
        String result = outputStream.toString();

        assertThat(result).contains("pobi : --");
        assertThat(result).contains("woni : -");
        assertThat(result).contains("jun :");
    }

}
