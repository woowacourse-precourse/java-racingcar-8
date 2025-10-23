package racingcar.view;

public class PrintTarget {

    private static final String FIX = "-";



    public void printCount(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print(FIX);
        }
        System.out.println();
    }
}
