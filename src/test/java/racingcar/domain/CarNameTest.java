package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarNameTest {
    
    @Test
    @DisplayName("정상적인 자동차 이름을 생성할 수 있다")
    void createValidCarName() {
        // given
        String name = "pobi";
        
        // when
        CarName carName = new CarName(name);
        
        // then
        assertThat(carName.getName()).isEqualTo("pobi");
    }
    
    @Test
    @DisplayName("공백이 포함된 이름은 앞뒤 공백을 제거한다")
    void trimWhitespace() {
        // given
        String name = "  pobi  ";
        
        // when
        CarName carName = new CarName(name);
        
        // then
        assertThat(carName.getName()).isEqualTo("pobi");
    }
    
    @Test
    @DisplayName("5자 이름은 정상적으로 생성된다")
    void createFiveCharacterName() {
        // given
        String name = "abcde";
        
        // when
        CarName carName = new CarName(name);
        
        // then
        assertThat(carName.getName()).isEqualTo("abcde");
    }
    
    @ParameterizedTest
    @ValueSource(strings = {"", " ", "  ", "   "})
    @DisplayName("빈 이름이나 공백만 있는 이름은 예외를 발생시킨다")
    void throwExceptionForEmptyName(String invalidName) {
        // when & then
        assertThatThrownBy(() -> new CarName(invalidName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 비어있을 수 없습니다.");
    }
    
    @Test
    @DisplayName("null 이름은 예외를 발생시킨다")
    void throwExceptionForNullName() {
        // when & then
        assertThatThrownBy(() -> new CarName(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 비어있을 수 없습니다.");
    }
    
    @Test
    @DisplayName("6자 이상의 이름은 예외를 발생시킨다")
    void throwExceptionForLongName() {
        // given
        String longName = "abcdef";
        
        // when & then
        assertThatThrownBy(() -> new CarName(longName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하여야 합니다.");
    }
    
    @Test
    @DisplayName("같은 이름을 가진 CarName은 equals에서 true를 반환한다")
    void equalsSameName() {
        // given
        CarName carName1 = new CarName("pobi");
        CarName carName2 = new CarName("pobi");
        
        // when & then
        assertThat(carName1).isEqualTo(carName2);
    }
    
    @Test
    @DisplayName("다른 이름을 가진 CarName은 equals에서 false를 반환한다")
    void equalsDifferentName() {
        // given
        CarName carName1 = new CarName("pobi");
        CarName carName2 = new CarName("woni");
        
        // when & then
        assertThat(carName1).isNotEqualTo(carName2);
    }
    
    @Test
    @DisplayName("toString은 이름을 반환한다")
    void toStringReturnsName() {
        // given
        CarName carName = new CarName("pobi");
        
        // when & then
        assertThat(carName.toString()).isEqualTo("pobi");
    }
}
