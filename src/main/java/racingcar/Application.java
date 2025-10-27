package racingcar;

public class Application {
    public static void main(String[] args) {

        // 1. 입력 기능
        String carNamesInput = InputView.readCarNames();
        String tryCountInput = InputView.readTryCount();

        // (임시) 입력이 잘 되었는지 확인
        System.out.println("입력된 차 이름: " + carNamesInput);
        System.out.println("입력된 시도 횟수: " + tryCountInput);

    }
}
