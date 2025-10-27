package racingcar.helper;

import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.Console;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class SystemInputTestHelperTest {
    @AfterEach
    void tearDown() {
        SystemInputTestHelper.restore();
        Console.close();
    }

    @Test
    void 테스트_헬퍼_시스템_입력_설정에_성공한다() {
        SystemInputTestHelper.setInput("some input1", "some input2");
        assertThat(Console.readLine()).isEqualTo("some input1");
        assertThat(Console.readLine()).isEqualTo("some input2");
    }
}
