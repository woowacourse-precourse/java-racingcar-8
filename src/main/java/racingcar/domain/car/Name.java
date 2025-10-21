package racingcar.domain.car;

import racingcar.interfaces.adapter.outbound.ErrorMessages;

public class Name {
    private final String name;

    public Name(String name) {
        nameLengthValidate(name);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    private void nameLengthValidate(String name) {
        if (name.length() >= 6) {
            throw new IllegalArgumentException(ErrorMessages.NAME_LENGTH_ERROR.formatObject(name));
        }
    }
}
