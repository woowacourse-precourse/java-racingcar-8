package racingcar.domain.move;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RandomNumberGeneratorTest {
    
    @Test
    @DisplayName("RandomNumberGenerator 0~9 사이 값 생성")
    void generateRandomNumber() {
        RandomNumberGenerator generator = new RandomNumberGenerator();
        
        int value = generator.generate();
        
        assertThat(value).isBetween(0, 9);
    }
}