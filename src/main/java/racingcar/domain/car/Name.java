package racingcar.domain.car;

import racingcar.interfaces.adapter.outbound.ErrorMessages;

import java.util.Objects;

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
            throw new IllegalArgumentException(ErrorMessages.CAR_NAME_LENGTH_ERROR.formatObject(name));
        }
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
}
