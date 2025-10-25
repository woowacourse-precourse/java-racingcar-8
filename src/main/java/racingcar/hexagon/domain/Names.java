package racingcar.hexagon.domain;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class Names implements Iterable<Name> {
    private final Set<Name> names = new LinkedHashSet<>();

    public void append(String literal) {
        Name name = Name.of(literal);
        assertNotDuplicated(name);

        names.add(name);
    }

    private void assertNotDuplicated(Name name) {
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
        Names other = (Names) o;
        return Objects.equals(names, other.names);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(names);
    }
}
