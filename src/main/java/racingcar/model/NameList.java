package racingcar.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NameList {
    private final List<String> names;

    public NameList(List<String> names) {
        this.names = names;
    }

    public NameList(String names) {
        String[] nameArray = names.split(Delimiter.SYMBOL);
        this.names = Arrays.stream(nameArray).toList();
    }

    public List<String> getNames() {
        return new ArrayList<>(names);
    }

    @Override
    public String toString() {
        List<String> names = this.names;
        return String.join(Delimiter.SYMBOL + " ", names);
    }
}
