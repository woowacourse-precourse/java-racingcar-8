package racingcar.domain.input;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TryCountTest {
    
    @Test
    @DisplayName("TryCount 생성 성공 case")
    void createTryCountSuccess() {
        TryCount tryCount = new TryCount("5");
        
        assertThat(tryCount.getValue()).isEqualTo(5);
    }
    
    @Test
    @DisplayName("TryCount 생성 실패 case - 숫자가 아닌 문자열")
    void createTryCountFailureWithNonNumeric() {
        assertThrows(IllegalArgumentException.class, () -> new TryCount("abc"));
    }
    
    @Test
    @DisplayName("TryCount 생성 실패 case - 1 미만 숫자")
    void createTryCountFailureWithZero() {
        assertThrows(IllegalArgumentException.class, () -> new TryCount("0"));
    }
}
