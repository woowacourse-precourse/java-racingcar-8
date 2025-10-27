package racingcar.io;

import java.util.LinkedList;
import java.util.Queue;

public class FakeConsoleIO implements IOAdaptor {

    private final Queue<String> inputs = new LinkedList<>();
    private final StringBuilder output = new StringBuilder();

    @Override
    public String promptLine(String message) {
        output.append(message).append("\n");
        return inputs.poll();
    }

    @Override
    public void println(String s) {
        output.append(s).append("\n");
    }

    public void addInput(String input) {
        inputs.add(input);
    }

    public String getOutput() {
        return output.toString();
    }
}
