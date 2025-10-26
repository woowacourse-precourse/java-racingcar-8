package racingcar.view;

public class OutputView {

    public static void printStartMessage() {
        System.out.println("자동차 경주 게임을 시작합니다. ");
    }

    public static void printErrorMessage(String message) {
        System.out.println("[ERROR] " + message);
    }
}
