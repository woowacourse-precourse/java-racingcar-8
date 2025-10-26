package racingcar.domain.name;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NamesTest {
    
    @Test
    @DisplayName("유효한 Name 리스트로 Names 생성")
    void createValidNames() {
        List<Name> nameList = Arrays.asList(
                new Name("pobi"),
                new Name("woni"),
                new Name("jun")
        );
        
        Names names = new Names(nameList);
        
        assertThat(names.getNames().get(0).getValue()).isEqualTo("pobi");
        assertThat(names.getNames().get(1).getValue()).isEqualTo("woni");
        assertThat(names.getNames().get(2).getValue()).isEqualTo("jun");
    }
    
    @Test
    @DisplayName("중복 이름으로 Names 생성 실패")
    void createNamesWithDuplicate() {
        List<Name> nameList = Arrays.asList(
                new Name("pobi"),
                new Name("woni"),
                new Name("pobi")
        );
        
        assertThrows(IllegalArgumentException.class, () -> new Names(nameList));
    }
}
