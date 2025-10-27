package racingcar;

public class Application {
    public static void main(String[] args) {
        RacingGame racingGame = new RacingGame();
        try {
            new RacingGame().start();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
