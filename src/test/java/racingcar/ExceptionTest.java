package racingcar;

import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.view.InputView;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ExceptionTest {

    @Test
    void 이름이_공백이면_예외() {
        assertThatThrownBy(() -> new Car("   "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도_횟수_음수면_예외() {
        InputStream originalIn = System.in;
        try {
            System.setIn(new ByteArrayInputStream("-1\n".getBytes(StandardCharsets.UTF_8)));
            InputView inputView = new InputView();
            assertThatThrownBy(inputView::inputTryCount)
                    .isInstanceOf(IllegalArgumentException.class);
        } finally {
            System.setIn(originalIn);
        }
    }
}


