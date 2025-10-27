package racingcar.domain.car;

import racingcar.interfaces.adapter.outbound.ErrorMessages;

import java.util.Objects;

public class Name {
    private static final int MAX_NAME_LENGTH = 5;
    private final String name;

    public Name(String name) {
        hasNameBlankValidate(name);
        nameLengthValidate(name);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Name name1)) return false;
        return Objects.equals(name, name1.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
    private void nameLengthValidate(String name) {
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(ErrorMessages.CAR_NAME_LENGTH_ERROR.formatObject(name));
        }
    }
    private void hasNameBlankValidate(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException(ErrorMessages.CAR_NAME_EMPTY_ERROR.formatObject());
        }
    }
}
