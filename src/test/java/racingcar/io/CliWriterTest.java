package racingcar.io;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

public class CliWriterTest {
    private ByteArrayOutputStream content;
    private CliWriter writer = new CliWriter();
    private String lineSeparator = System.lineSeparator();

    @BeforeEach
    void setUp() {
        content = new ByteArrayOutputStream();
        System.setOut(new PrintStream(content)); //콘솔 출력에서 content로 System.out의 출력 위치를 변경
    }

    @Test
    void 레이스_중인_자동차의_진행_상황을_형식에_맞게_출력한다() {
        List<CarStatus> statuses = List.of(
                new CarStatus("pobi", 3),
                new CarStatus("woni", 1)
        );

        writer.printRaceProgress(statuses);
        String lines = content.toString();
        String expectedOutput = "pobi : ---" + lineSeparator + "woni : -" + lineSeparator + lineSeparator;
        assertThat(lines).isEqualTo(expectedOutput);
    }

    @Test
    void 여러명_우승시_레이스_결과를_형식에_맞게_출력한다() {
        writer.printRaceResult(List.of("pobi", "woni"));
        String line = content.toString();
        String expectedOutput = "최종 우승자 : pobi, woni" + lineSeparator;
        assertThat(line).isEqualTo(expectedOutput);
    }

    @Test
    void 단일_우승시_레이스_결과를_형식에_맞게_출력한다() {
        writer.printRaceResult(List.of("pobi"));
        String line = content.toString();
        String expectedOutput = "최종 우승자 : pobi" + lineSeparator;
        assertThat(line).isEqualTo(expectedOutput);
    }
}
