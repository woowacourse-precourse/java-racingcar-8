package racingcar.client.task;

import java.util.Arrays;
import java.util.function.Predicate;
import racingcar.common.ClientRouter;
import racingcar.common.RouterName;

public class SaveTask extends TaskTemplate{
    private final static String START_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";

    public SaveTask(CustomConsole reader, ClientRouter router) {
        super(reader, router);
    }

    @Override
    protected void printStartStatement() {
        System.out.println(START_MESSAGE);
    }

    @Override
    protected void validate(String readLine) {
        if(readLine==null||readLine.isBlank()) {
            throw new IllegalArgumentException("read line is null or blank");
        }
        validateCarName(readLine, name -> name.isBlank()||name.length() > 5);
    }
    private void validateCarName(String readLine, Predicate<String> condition) {
        String[] carNames = readLine.split(",");
        boolean isError = Arrays.stream(carNames)
                .anyMatch(condition);
        if(isError||readLine.equals(",")) {
            throw new IllegalArgumentException("차 이름길이는 각 0 초과 5이하여야 한다.");
        }

        if(carNames.length!= Arrays.stream(carNames).distinct().count())
            throw new IllegalArgumentException("차이름이 중복되었습니다.");
    }

    @Override
    protected void printResult(String readLine) {
        getRouter().getResponse(RouterName.SAVE,readLine, Void.class);
    }
}
