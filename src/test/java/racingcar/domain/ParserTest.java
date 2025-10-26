package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.domain.util.Parser;

public class ParserTest {
    @Test
    void 쉼표로_구분된_이름들을_받아_Names_객체로_반환한다() {
        Parser parser = new Parser();
        String inputString = "KIA,FORD,AUDI";

        CarNames parsedNames = parser.parseName(inputString);

        CarName name1 = CarName.from("KIA");
        CarName name2 = CarName.from("FORD");
        CarName name3 = CarName.from("AUDI");

        CarNames names = CarNames.of(List.of(name1, name2, name3));

        assertThat(parsedNames).isEqualTo(names);
    }

    @Test
    void 이름의_앞과_뒤의_공백은_제거한다() {
        Parser parser = new Parser();
        String inputString = "  KIA,  FORD  ,  AUDI  ";

        CarNames parsedNames = parser.parseName(inputString);

        CarName name1 = CarName.from("KIA");
        CarName name2 = CarName.from("FORD");
        CarName name3 = CarName.from("AUDI");

        CarNames names = CarNames.of(List.of(name1, name2, name3));

        assertThat(parsedNames).isEqualTo(names);
    }
}
