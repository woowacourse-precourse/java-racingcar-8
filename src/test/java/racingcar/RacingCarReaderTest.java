package racingcar;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.io.RacingCarReader;
import racingcar.utils.FixedNumberGenerator;
import racingcar.utils.NumberGenerator;
import racingcar.validator.RacingCarInputValidator;

public class RacingCarReaderTest {

    private final InputStream standardIn = System.in;
    private ByteArrayInputStream inputMessage;
    private RacingCarReader reader;

    // stub을 위한 변수들
    private static final int STUB_TRY_COUNT = 10;
    private String capturedNameInput = null;
    private String capturedCountInput = null;

    //익명 클래스로 validator stubbing하기
    private final RacingCarInputValidator validator = new RacingCarInputValidator(

    ) {
        @Override
        public List nameValidate(String input) {
            capturedNameInput = input;
            String[] names = input.split(",");
            return List.of(names);
        }

        @Override
        public int numberValidate(String input) {
            capturedCountInput = input;
            try {
                Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {

            }
            return STUB_TRY_COUNT;
        }
    };

    @BeforeEach
    void init() {
        reader = new RacingCarReader(validator);
        capturedNameInput = null;
        capturedCountInput = null;
    }

    private void setInput(String input) {
        inputMessage = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputMessage);
    }

    @AfterEach
    void tearDown() {
        System.setIn(standardIn);
    }

    @Test
    void 입력_테스트() {
        // given
        String carNames = "st ub1,st ub2";
        String tryCount = "10";
        String input = carNames + "\n" + tryCount + "\n";
        setInput(input);

        // 💡 Validator가 반환할 것으로 예상되는 List의 내용
        List<String> expectedCarList = List.of("st ub1", "st ub2");

        // when
        reader.read();

        // then 1
        assertEquals(carNames, capturedNameInput,
                "이름 문자열이 Validator에 변경 없이 전달되어야 합니다.");

        // then 2
        assertEquals(tryCount, capturedCountInput,
                "횟수 문자열이 Validator에 변경 없이 전달되어야 합니다.");
    }
}
