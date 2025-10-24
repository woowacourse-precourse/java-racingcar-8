package racingcar.view;

public class PrintTarget {

    private static final String DISTANCE = "-";

    public void printCount(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print(DISTANCE);
        }
        System.out.println();
    }
}
