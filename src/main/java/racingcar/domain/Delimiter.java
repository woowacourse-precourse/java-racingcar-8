package racingcar.domain;

import java.text.MessageFormat;

public class Delimiter {
    public static final String SYMBOL = ",";
    public static final String SYMBOL_KOR = "쉼표";
    public static final String TOSTRING_KOR = MessageFormat.format("{0}({1})", SYMBOL_KOR, SYMBOL);
}
