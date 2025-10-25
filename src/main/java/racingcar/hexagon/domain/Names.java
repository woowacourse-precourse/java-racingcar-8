package racingcar.hexagon.domain;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class Names implements Iterable<Name> {
    private final Set<Name> names = new LinkedHashSet<>();

    public void append(Name name) {
        assertNotDuplicated(name);
        names.add(name);
    }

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
}
