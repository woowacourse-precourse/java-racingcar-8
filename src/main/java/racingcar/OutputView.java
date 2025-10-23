package racingcar;

public class OutputView {

    private static final String RESULT_MESSAGE = "실행 결과";
    private static final String COLON = " : ";
    private static final String HYPHEN = "-";

    public static void printResultMessage() {
        System.out.println(RESULT_MESSAGE);
    }
    public static void printCarStatus(Car car) {
        System.out.println(car.getName() + COLON + HYPHEN.repeat(car.getMove()));
    }
}
