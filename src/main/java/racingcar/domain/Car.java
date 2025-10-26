package racingcar.domain;
import racingcar.view.InputView;
public class Car {

    private final String name;

    public Car(String name) {
        checkName(name);
        this.name = name;
    }

    private void checkName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }
    }

    public String getName() {
        return name;
    }

}
