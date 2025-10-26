package racingcar.game;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class RandomValueGeneratorTest {

    @Test
    @DisplayName("생성된 값이 0 이상 9 이하인지 확인")
    void generateRandomValue_WithinRange() {
        // when
        int randomValue = RandomValueGenerator.generate();

        // then
        assertThat(randomValue).isBetween(0, 9);
    }

    @Test
    @DisplayName("반복 테스트: 여러 번 생성하여 범위 내 값 생성 확인")
    void generateRandomValue_MultipleGenerations() {
        // given
        Set<Integer> generatedValues = new HashSet<>();
        int testCount = 1000;

        // when
        for (int i = 0; i < testCount; i++) {
            int randomValue = RandomValueGenerator.generate();
            generatedValues.add(randomValue);
        }

        // then
        assertThat(generatedValues).allMatch(value -> value >= 0 && value <= 9);
        assertThat(generatedValues.size()).isGreaterThan(1); // 다양한 값이 생성되는지 확인
    }

    @Test
    @DisplayName("타입 검증: 반환값이 정수형인지 확인")
    void generateRandomValue_ReturnType() {

        // when
        int randomValue = RandomValueGenerator.generate();

        // then
        assertThat(randomValue).isInstanceOf(Integer.class);
    }

}
