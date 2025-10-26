package racingcar;

public class Application {
    public static void main(String[] args) {
        new RacingController().run(); // 예외를 잡지 않고 그대로 던지게 둠
    }
}