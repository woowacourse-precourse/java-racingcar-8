package racingcar.ui;

public class OutPut {

    public static void askCarNames(){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    public static void askAttemptCounts(){
        System.out.println("시도할 횟수는 몇 회인가요?");
    }

    public static void printHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public static void printRoundLine(String name, int position) {
        System.out.print(name + " : ");
        for (int i = 0; i < position; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    public static void printBlankLine() {
        System.out.println();
    }

    public static void printWinners(String line) {
        System.out.println("최종 우승자 : " + line);
    }

}
