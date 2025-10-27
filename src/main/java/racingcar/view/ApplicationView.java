package racingcar.view;

public class ApplicationView {

    private final InputReader reader;
    private final OutputWriter writer;

    public ApplicationView(InputReader reader, OutputWriter writer) {
        this.reader = reader;
        this.writer = writer;
    }

    public String requestCarName() {
        writer.printCarNameInputMessage();
        return reader.getCarNames();
    }

    public int requestTryCount() {
        writer.printTryCountInputMessage();
        return reader.getTryNumber();
    }

    public void showProcessMessage() {
        writer.printProcessMessage();
    }

    public void showRoundResult(String result) {
        writer.printRoundResult(result);
    }

    public void showWinners(String winners) {
        writer.printWinners(winners);
    }

}
