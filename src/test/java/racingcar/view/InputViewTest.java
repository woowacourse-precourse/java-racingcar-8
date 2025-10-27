package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import org.junit.jupiter.api.*;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InputViewTest {

    private final InputStream originalIn = System.in;

    @AfterEach
    void tearDown() {
        System.setIn(originalIn);
        resetConsoleScanner();
    }

    private void provideInput(String input) {
        System.setIn(new ByteArrayInputStream((input + "\n").getBytes(StandardCharsets.UTF_8)));
        resetConsoleScanner();
    }

    private void resetConsoleScanner() {
        try {
            Field f = Console.class.getDeclaredField("scanner");
            f.setAccessible(true);
            f.set(null, new java.util.Scanner(System.in));
        } catch (Exception e) {
            throw new RuntimeException("Failed to reset Console.scanner", e);
        }
    }

    @Test
    @DisplayName("자동차 이름: 정상 입력 - 쉼표 기준 분리 및 trim 확인")
    void getCarNames_success() {
        provideInput("  pobi,crong ,  honux ");
        InputView view = new InputView();

        List<String> names = view.getCarNames();

        assertEquals(3, names.size());
        assertEquals("pobi", names.get(0));
        assertEquals("crong", names.get(1));
        assertEquals("honux", names.get(2));
    }

    @Test
    @DisplayName("자동차 이름: 빈 이름 포함 시 예외")
    void getCarNames_fail_blankName() {
        provideInput("pobi,   ,honux");
        InputView view = new InputView();

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, view::getCarNames);
        assertEquals("자동차 이름은 비어 있을 수 없습니다.", ex.getMessage());
    }

    @Test
    @DisplayName("자동차 이름: 길이 1~5 범위 벗어나면 예외")
    void getCarNames_fail_lengthOutOfRange() {
        provideInput("pobi,honuxxx");
        InputView view = new InputView();

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, view::getCarNames);
        assertEquals("자동차 이름은 1~5자여야 합니다.", ex.getMessage());
    }

    @Test
    @DisplayName("시도 횟수: 정상 입력")
    void getTryCount_success() {
        provideInput("5");
        InputView view = new InputView();

        int count = view.getTryCount();

        assertEquals(5, count);
    }

    @Test
    @DisplayName("시도 횟수: 숫자 아님 → 예외")
    void getTryCount_fail_notNumber() {
        provideInput("abc");
        InputView view = new InputView();

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, view::getTryCount);
        assertEquals("시도 횟수는 숫자여야 합니다.", ex.getMessage());
    }

    @Test
    @DisplayName("시도 횟수: 0 이하 → 예외")
    void getTryCount_fail_nonPositive() {
        provideInput("0");
        InputView view = new InputView();

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, view::getTryCount);
        assertEquals("시도 횟수는 1회 이상이어야 합니다.", ex.getMessage());
    }

    @Test
    @DisplayName("시도 횟수: 앞뒤 공백을 trim 처리")
    void getTryCount_success_trimmed() {
        provideInput("   7   ");
        InputView view = new InputView();

        int count = view.getTryCount();

        assertEquals(7, count);
    }
}
