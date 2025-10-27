package racingcar.view;

public class ConsoleInput {

    InputProvider inputProvider;
    Validate validate;

    public ConsoleInput(InputProvider inputProvider, Validate validate) {
        this.inputProvider = inputProvider;
        this.validate = validate;
    }

    public String readCarName() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return readString();
    }

    public int readCarNumber() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return readInteger();
    }

    private String readString() {
        String input = inputProvider.readLine();
        validate.blank(input);
        validate.carNameFormat(input);
        return input;
    }

    private int readInteger() {
        String input = inputProvider.readLine();
        validate.blank(input);
        validate.carNumber(input);
        return Integer.parseInt(input);
    }
}