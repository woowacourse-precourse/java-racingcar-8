package racingcar.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;

public class RandomGeneratorTest
{
    private RandomGenerator generator;

    @BeforeEach
    void setUp()
    {
        generator = new RandomGenerator();
    }

    @Test
    @DisplayName("랜덤 값이 1,2,3,4,5 순서대로 나오는지 테스트")
    void 랜덤_값_테스트()
    {
        assertRandomNumberInRangeTest(
                () -> {
                    int[] result = generator.returnArray(6);

                    assertThat(result).containsExactly(1, 2, 3, 4, 5, 5);
                },
                1, 2, 3, 4, 5, 5  // 이 값들이 순서대로 반환됨
        );
    }

    @Test
    @DisplayName("랜덤 테스트")
    void 배열_크기_테스트()
    {
        int[] result = generator.returnArray(5);
        assertThat(result).hasSize(5);
    }

    @Test
    @DisplayName("생성된 숫자가 0~9 범위인지 확인")
    void 숫자_범위_확인()
    {
        int[] result = generator.returnArray(10);

        for (int number : result)
        {
            assertThat(number).isBetween(0, 9);
        }
    }
}
