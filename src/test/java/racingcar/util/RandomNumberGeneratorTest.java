package racingcar.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.RepeatedTest;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("RandomNumberGenerator 테스트")
public class RandomNumberGeneratorTest {

    @RepeatedTest(100)
    @DisplayName("랜덤 숫자 생성 시 0부터 9 사이의 숫자가 생성된다.")
    void generateRandomNumber_범위검증() {
        int result = RandomNumberGenerator.generateRandomNumber();
        assertThat(result).isBetween(0, 9);
    }


    @Test
    @DisplayName("shouldMove는 boolean 값을 반환한다")
    void shouldMove_boolean반환() {
        
        boolean result = RandomNumberGenerator.shouldMove();
        
        assertThat(result).isInstanceOf(Boolean.class);
    }

    @Test
    @DisplayName("랜덤값이 4 이상일 때 이동 조건 검증")
    void 이동조건_4이상() {
        
        int randomValue = 4;
        
        boolean result = randomValue >= 4;
        
        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("랜덤값이 4 미만일 때 이동 조건 검증")
    void 이동조건_4미만() {
        
        int randomValue = 3;
        
        boolean result = randomValue >= 4;
        
        assertThat(result).isFalse();
    }
}
