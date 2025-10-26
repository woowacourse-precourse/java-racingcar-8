package racingcar.domain.name;

import racingcar.constant.ErrorMessage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Names {
    private final List<Name> names;
    
    public Names(List<Name> names) {
        validate(names);
        this.names = List.copyOf(names);
    }
    
    private void validate(List<Name> names) {
        validateDuplicate(names);
    }
    
    private void validateDuplicate(List<Name> names) {
        Set<Name> delDuplicateNames = new HashSet<>(names);
        if (delDuplicateNames.size() != names.size()) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_NAME);
        }
    }
    
    public List<Name> getNames() {
        return names;
    }
}