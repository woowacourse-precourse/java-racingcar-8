package racingcar.domain;

public class CarName {
    private final String name;

    private CarName(String name) {
        validate(name);
        this.name = name;
    }

    public static CarName from(String name) {
        return new CarName(name);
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
    public String toString() {
        return this.name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CarName otherCarName = (CarName) o;
        return name.equals(otherCarName.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
