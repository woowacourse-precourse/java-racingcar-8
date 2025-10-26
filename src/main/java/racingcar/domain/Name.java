package racingcar.domain;

public class Name {
    private final String name;

    private Name(String name) {
        validate(name);
        this.name = name;
    }

    public static Name from(String name) {
        return new Name(name);
    }

    private void validate(String name) {
        if(name.length() > 5) {
            throw (new IllegalArgumentException("이름은 5자 이하여야 합니다"));
        }
        if(name.isEmpty()) {
            throw (new IllegalArgumentException("이름은 공백일 수 없습니다"));
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Name otherName = (Name) o;
        return name.equals(otherName.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
