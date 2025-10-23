package racingcar.view;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import org.junit.jupiter.api.Test;

class InputViewTest {
    @Test
    void 시도할_횟수가_문자열로_주어질때(){
        String input = "ab\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        assertThrows(IllegalArgumentException.class, () -> {
            InputView.getTrialCount();
        });
    }
}