package racingcar.io;

import java.util.List;

public class CliWriter implements Writer {
    private static final String CAR_NAME_QUESTION = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String TRY_COUNT_QUESTION = "시도할 횟수는 몇 회인가요?";
    private static final String RACE_RESULT_HEADER = "실행 결과";
    private static final String CAR_PROGRESS_TEMPLATE = "%s : %s";
    private static final String PROGRESS_BAR = "-";
    private static final String WINNER_MESSAGE_TEMPLATE = "최종 우승자 : %s";

    @Override
    public void askForCarNames() {
        print(CAR_NAME_QUESTION);
    }

    @Override
    public void askForTryCount() {
        print(TRY_COUNT_QUESTION);
    }

    @Override
    public void printRaceResultHeader() {
        print(RACE_RESULT_HEADER);
    }

    @Override
    public void printRaceProgress(List<CarStatus> cars) {
        cars.forEach(car -> printCarProgress(car.name(), car.position()));
        printNewLine();
    }

    private void printCarProgress(String carName, int position) {
        print(String.format(CAR_PROGRESS_TEMPLATE, carName, convertPositionToProgressBar(position)));
    }

    private String convertPositionToProgressBar(int position) {
        return PROGRESS_BAR.repeat(position);
    }

    @Override
    public void printRaceResult(List<String> winnerNames) {
        String formattedNames = String.join(", ", winnerNames);
        print(String.format(WINNER_MESSAGE_TEMPLATE, formattedNames));
    }

    public void printNewLine() {
        print("");
    }

    @Override
    public void print(String message) {
        System.out.println(message);
    }
}
