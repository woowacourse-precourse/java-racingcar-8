package racingcar.domain.car;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PositionTest {
    
    @Test
    @DisplayName("초기 위치는 0확인 case")
    void createInitialPosition() {
        Position position = Position.initial();
        
        assertThat(position.getValue()).isEqualTo(0);
    }
    
    @Test
    @DisplayName("Position 음수 값 생성 실패 case")
    void createPositionWithNegativeValue() {
        int negativeValue = -1;
        
        assertThrows(IllegalArgumentException.class, () -> new Position(negativeValue));
    }
    
    @Test
    @DisplayName("increase 메서드는 위치를 1 증가시킨 새로운 Position을 반환한다")
    void increasePosition() {
        Position position = new Position(3);
        
        Position increased = position.increase();
        
        assertThat(increased.getValue()).isEqualTo(4);
        assertThat(position.getValue()).isEqualTo(3); // 원본은 변경되지 않음
    }
    
    @Test
    @DisplayName("isGreaterThan은 다른 Position보다 큰지 비교한다")
    void compareGreaterThan() {
        // given
        Position position1 = new Position(5);
        Position position2 = new Position(3);
        
        // when & then
        assertThat(position1.isGreaterThan(position2)).isTrue();
        assertThat(position2.isGreaterThan(position1)).isFalse();
    }
    
    @Test
    @DisplayName("isSameAs는 다른 Position과 같은지 비교한다")
    void compareSameAs() {
        // given
        Position position1 = new Position(5);
        Position position2 = new Position(5);
        Position position3 = new Position(3);
        
        // when & then
        assertThat(position1.isSameAs(position2)).isTrue();
        assertThat(position1.isSameAs(position3)).isFalse();
    }
}

