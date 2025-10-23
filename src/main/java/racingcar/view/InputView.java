package racingcar.view;

/**
 * 출력을 담당하는 유틸리티 클래스
 */
public class InputView {

    /**
     * 객체 생성 및 상속 방지
     */
    private InputView() {
        throw new AssertionError();
    }

    public static void printRacingCarNamesInputPrompt() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    public static void printRoundInputPrompt() {
        System.out.println("시도할 횟수는 몇 회인가요?");
    }
}
