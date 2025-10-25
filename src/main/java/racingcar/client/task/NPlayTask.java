package racingcar.client.task;


public class NPlayTask implements TaskRunnable{
    private final CustomConsole customConsole;
    private final PlayTask playTask;

    public NPlayTask(CustomConsole customConsole, PlayTask playTask) {
        this.customConsole = customConsole;
        this.playTask = playTask;
    }

    @Override
    public void run() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String readLine= customConsole.readLine();
        validate(readLine);

        System.out.println();
        System.out.println("실행 결과");
        for (int i = 0; i <Integer.parseInt(readLine) ; i++) {
            playTask.run();
        }
    }

    private void validate(String readLine) {
        if (readLine == null) {
            throw new IllegalArgumentException("시도할 횟수는 널이 될수 없다.");
        }
        Integer.parseInt(readLine);
    }
}
