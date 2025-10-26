package racingcar.view;

public class OutputView {
    public void printPhrase() {
        System.out.println("실행 결과");
    }

    public void printCurrentLocation(String name, int location) {
        System.out.println(name + " : " + location);
    }

    public void printWinner() {
        System.out.print("최종 우승자 : ");
        // cars 작성 후 우승자 출력 기능 작성
    }
}
