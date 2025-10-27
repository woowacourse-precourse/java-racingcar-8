package racingcar.hexagon.domain;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;

public class Names implements Iterable<Name> {
    private final List<Name> names;

    public Names() {
        names = List.of();
    }

    private Names(List<Name> names) {
        this.names = List.copyOf(names);
    }

    public Names add(Name name) {
        assertUnique(name);

        List<Name> newNames = new ArrayList<>(names);
        newNames.add(name);

        return new Names(newNames);
    }

    private void assertUnique(Name name) {
        if (names.contains(name)) {
            throw new IllegalArgumentException("중복된 이름입니다 : " + name);
        }
    }

    @Override
    public Iterator<Name> iterator() {
        return names.iterator();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Names otherNames = (Names) o;
        return Objects.equals(names, otherNames.names);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(names);
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Names.class.getSimpleName() + "[", "]")
                .add("names=" + names)
                .toString();
    }
}
