package racingcar;

import racingcar.input.* ;

public class Application {

    private final InputReader inputReader;
    private final InputValidator inputValidator;

    public Application(InputReader inputReader, InputValidator inputValidator) {
        this.inputReader = inputReader;
        this.inputValidator = inputValidator;
    }

    public static void main(String[] args) {
        Application app = new Application(
                new InputReader(),
                new InputValidator()
        );
        app.run();
    }

    public void run() {
        try {
            // 입력 받기
            String namesInput = inputReader.readCarNames();
            String tryCountInput = inputReader.readTryCount();

            // 검증 및 파싱 처리
            ParsedInput parsedInput = inputValidator.validate(namesInput, tryCountInput);

            // 경주 실행 + 결과 출력

        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
            throw e;
        }
    }
}
