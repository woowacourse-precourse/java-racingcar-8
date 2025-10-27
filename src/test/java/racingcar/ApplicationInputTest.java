package racingcar;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ApplicationInputTest {
    private InputStream systemIn;
    private final InputStream defaultIn = System.in;
    private ArrayList<String> answer;

    @BeforeEach
    void setInputStream() {
        // 각 테스트 시작 전, 원래 System.in을 백업
        System.setIn(defaultIn);
    }

    @AfterEach
    void resetInput() {
        System.setIn(defaultIn);
        if (answer != null) {
            answer.clear();
        }
    }

    void provideInput(String data) {
        ByteArrayInputStream testIn = new ByteArrayInputStream(data.getBytes());
        System.setIn(testIn);
    }

    void init() {
        answer = new ArrayList<>();
        answer.add("pobi");
        answer.add("woni");
        answer.add("jun");
    }

    void initWithInput(String input) {
        String[] splitted = input.replaceAll("\\s", "").split(",");
        answer = new ArrayList<>(Arrays.asList(splitted));
    }

    /*
    @Test
    void testGetCarNames() { // 자동차 이름 제대로 구분
        String input = "pobi,woni,jun\n";
        init();
        provideInput(input);
        Assertions.assertEquals(answer, GameInput.getCarNamesTest());
    }

    @Test
    void testgetCarNamesWithBlank() { // 공백이 포함되어도 제대로 구분하는지 확인
        String input = "pobi ,     woni,      jun\n";
        init();
        provideInput(input);
        Assertions.assertEquals(answer, GameInput.getCarNamesTest());
    }

    @Test
    void testgetCarNamesWithUpperCase() { // 대문자여도 제대로 구분하는지 확인
        String input = "POBI,WONI,JUN,YOON\n";
        initWithInput(input);
        provideInput(input);
        Assertions.assertEquals(answer, GameInput.getCarNamesTest());
    }

    @Test
    void testgetCarNamesWithNumbers() { // 숫자여도 제대로 구분하는지 확인
        String input = "123,456,789,00000\n";
        initWithInput(input);
        provideInput(input);
        Assertions.assertEquals(answer, GameInput.getCarNamesTest());
    }


    @Test
    void testgetCarNamesWrongDelimiter() { // 구분자를 틀리게 썼을때
        String input = "pobi+woni/jun^Yoon\n";
        provideInput(input);
        Assertions.assertThrows(IllegalArgumentException.class, GameInput::getCarNames, "There was no exception.");


    }

    @Test
    void testgetCarNamesEmptyLine() { // 빈 줄을 입력했을떄
        String input = "\n";
        provideInput(input);
        Assertions.assertThrows(IllegalArgumentException.class, GameInput::getCarNames, "There was no exception.");
    }


    @Test
    void testCarNamesLengthOver5() {// 자동차 이름 5자 넘을때
        String input = "ani,brown,charlotte\n";
        provideInput(input);
        Assertions.assertThrows(IllegalArgumentException.class, GameInput::getCarNames, "There was no exception.");
    }

    @Test
    void testCarNamesWithSpecialChar() { // 특수문자 있을때 예외 처리
        String input = "a(i,br|wn,*_12+\n";
        provideInput(input);
        Assertions.assertThrows(IllegalArgumentException.class, GameInput::getCarNames, "There was no exception.");
    }

    @Test
    void testCarNamesWithDuplicated() {// 중복된 이름
        String input = "pobi,woni,jun,jun\n";
        provideInput(input);
        Assertions.assertThrows(IllegalArgumentException.class, GameInput::getCarNames, "There was no exception.");
    }

    @Test
    void testCarNamesNumberOver10() { // 10개 이상의 이름을 입력했을때
        String input = "a,b,c,d,e,f,g,h,i,j,k,l,m,n,o,p\n";
        provideInput(input);
        Assertions.assertThrows(IllegalArgumentException.class, GameInput::getCarNames, "There was no exception.");
    }

    @Test
    void testCarNamesWithLength1() { // 한글자로 된 이름도 되는지 체크
        String input = "a,b,c,d,e,f\n";
        initWithInput(input);
        provideInput(input);
        Assertions.assertEquals(answer, GameInput.getCarNamesTest());
    }

    @Test
    void testGetAttempts() { // 올바른 횟수 입력
        int answer = 14;
        String input = answer+"\n";
        provideInput(input);
        Assertions.assertEquals(answer, GameInput.getAttempts());
    }

    @Test
    void testGetAttemptsWithBlank() { // 공백과 함께 올바른 횟수 입력
        int answer = 12;
        String input = "         "+answer+" \n";
        provideInput(input);
        Assertions.assertEquals(answer, GameInput.getAttempts());
    }

    @Test
    void testAttemptsOver30() { // 횟수가 30을 넘을때
        int answer = 35;
        String input = answer+"\n";
        provideInput(input);
        Assertions.assertThrows(IllegalArgumentException.class, GameInput::getAttempts, "There was no exception.");
    }

    @Test
    void testAttemptsIsDouble() { // 입력한 횟수가 소수일때
        double answer = 35.4;
        String input = answer+"\n";
        provideInput(input);
        Assertions.assertThrows(IllegalArgumentException.class, GameInput::getAttempts, "There was no exception.");
    }
    @Test
    void testAttemptsIsFloat() { // 입력한 횟수가 정수로 바뀔수 없는 문자열일때
        String input = "This is a test input."+"\n";
        provideInput(input);
        Assertions.assertThrows(IllegalArgumentException.class, GameInput::getAttempts, "There was no exception.");
    }
     */
}
