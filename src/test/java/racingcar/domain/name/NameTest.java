package racingcar.domain.name;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NameTest {
    
    @Test
    @DisplayName("유효한 이름으로 Name 생성")
    void createValidName() {
 
        Name name = new Name("pobi");
        
        assertThat(name.getValue()).isEqualTo("pobi");
    }
    
    @Test
    @DisplayName("Name 생성 실패 case - 빈 문자열")
    void createNameWithBlank() {

        String testName = "";

        assertThrows(IllegalArgumentException.class, () -> new Name(testName));
    }
    
    @Test
    @DisplayName("Name 생성 실패 case - 6자 이상 이름")
    void createNameWithTooLong() {

        String testName = "abcdef";

        assertThrows(IllegalArgumentException.class, () -> new Name(testName));
    }
}
