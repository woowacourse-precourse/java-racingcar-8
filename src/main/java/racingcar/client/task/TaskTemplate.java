package racingcar.client.task;

import racingcar.common.ClientRouter;

public abstract class TaskTemplate implements TaskRunnable {
    private final CustomConsole reader;
    private final ClientRouter router;

    public TaskTemplate(CustomConsole reader, ClientRouter router) {
        this.reader = reader;
        this.router = router;
    }

    @Override
    public void run(){
        printStartStatement();
        String readLine = readLine();
        validate(readLine);

        printResult(readLine);
    }
    protected abstract void printStartStatement();
    protected abstract void validate(String readLine);
    protected abstract void printResult(String readLine);

    protected String readLine(){
        try(reader){
            return reader.readLine();
        }
    }

    protected ClientRouter getRouter() {
        return router;
    }
}
