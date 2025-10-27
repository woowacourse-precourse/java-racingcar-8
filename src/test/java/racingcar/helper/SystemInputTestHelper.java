package racingcar.helper;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class SystemInputTestHelper {
    private static final InputStream STANDARD_IN = System.in;
    private static final String lineBreak = "\n";

    private SystemInputTestHelper() {
    }

    public static void setInput(String... input) {
        String combinedInput = String.join(lineBreak, input) + lineBreak;
        ByteArrayInputStream in = new ByteArrayInputStream(combinedInput.getBytes());
        System.setIn(in);
    }

    public static void restore() {
        System.setIn(STANDARD_IN);
    }

}
