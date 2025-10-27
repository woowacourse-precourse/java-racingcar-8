package racingcar.domain.move;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DefaultMovePolicyTest {
    
    @Test
    @DisplayName("랜덤 값이 4 이상이면 이동해야 함")
    void shouldMoveWhenValueIsGreaterThanOrEqualTo4() {
        NumberGenerator generator = new FixedNumberGenerator(4);
        MovePolicy movePolicy = new DefaultMovePolicy(generator);
        
        boolean result = movePolicy.shouldMove();
        
        assertThat(result).isTrue();
    }
    
    @Test
    @DisplayName("랜덤 값이 3 이하면 이동하지 않아야 함")
    void shouldNotMoveWhenValueIsLessThan4() {
        NumberGenerator generator = new FixedNumberGenerator(3);
        MovePolicy movePolicy = new DefaultMovePolicy(generator);
        
        boolean result = movePolicy.shouldMove();
        
        assertThat(result).isFalse();
    }
    
    static class FixedNumberGenerator implements NumberGenerator {
        private final int value;
        
        FixedNumberGenerator(int value) {
            this.value = value;
        }
        
        @Override
        public int generate() {
            return value;
        }
    }
}