package racingcar.domain.name;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.input.Input;

import static org.assertj.core.api.Assertions.assertThat;

class NameParserTest {
    
    @Test
    @DisplayName("NameParser 파싱 성공 case")
    void parseNames() {
        Input input = new Input("pobi,woni,jun");
        
        Names names = NameParser.parse(input);

        assertThat(names.getNames())
                .extracting(Name::getValue)
                .containsExactly("pobi", "woni", "jun");
    }
    
    @Test
    @DisplayName("NameParser 파싱 성공 case - 이름 앞뒤 공백 제거")
    void parseNamesWithSpaces() {
        Input input = new Input(" pobi , woni , jun ");
        
        Names names = NameParser.parse(input);
        
        assertThat(names.getNames())
                .extracting(Name::getValue)
                .containsExactly("pobi", "woni", "jun");
    }
}

