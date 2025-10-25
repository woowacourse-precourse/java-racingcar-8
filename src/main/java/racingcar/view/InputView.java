package racingcar.view;

/**
 * 입력 프롬프트를 출력하는 뷰 클래스
 */
public class InputView {

    private static final String RACING_CAR_NAMES_INPUT_PROMPT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String ROUND_INPUT_PROMPT = "시도할 횟수는 몇 회인가요?";

    /**
     * 객체 생성 및 상속 방지
     */
    private InputView() {
        throw new AssertionError();
    }

    public static void printRacingCarNamesInputPrompt() {
        System.out.println(RACING_CAR_NAMES_INPUT_PROMPT);
    }

    public static void printRoundInputPrompt() {
        System.out.println(ROUND_INPUT_PROMPT);
    }
}
