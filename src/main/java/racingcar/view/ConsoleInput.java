package racingcar.view;

public class ConsoleInput {

    InputProvider inputProvider;
    Validate validate;

    ConsoleInput(InputProvider inputProvider, Validate validate) {
        this.inputProvider = inputProvider;
        this.validate = validate;
    }

    public void readCarName() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분");
        validate.carNameFormat(read());
    }

    public void readCarNumber() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        validate.carNumber(read());
    }

    private String read() {
        String input = inputProvider.readLine();
        validate.blank(input);
        return input;
    }


}