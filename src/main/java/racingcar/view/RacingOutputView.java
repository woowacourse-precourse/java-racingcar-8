package racingcar.view;

import java.util.List;
import racingcar.dto.CarDto;
import racingcar.model.delimiter.Delimiter;
import racingcar.model.delimiter.DelimiterProvider;

public class RacingOutputView implements OutputView {
    private static final String PROGRESS_SEPARATOR = " : ";
    private static final String FORWARD_INDICATOR = "-";

    private final DelimiterProvider delimiterProvider;

    public RacingOutputView(
            DelimiterProvider delimiterProvider
    ) {
        this.delimiterProvider = delimiterProvider;
    }

    @Override
    public void printCarNameGuide() {
        Delimiter delimiter = delimiterProvider.carNameDelimiter();

        System.out.printf(
                "경주할 자동차 이름을 입력하세요.(이름은 %s(%s) 기준으로 구분)" + System.lineSeparator(),
                delimiter.getName(),
                delimiter.getValue()
        );
    }

    @Override
    public void printForwardCountGuide() {
        System.out.println("시도할 횟수는 몇 회인가요?");
    }

    @Override
    public void printRaceProgressHeader() {
        System.out.println("실행 결과");
    }

    @Override
    public void printRaceProgress(List<CarDto> cars) {
        for (CarDto car : cars) {
            String output = convertToProgressOutput(car);
            System.out.println(output);
        }

        System.out.println();
    }

    @Override
    public void printRaceResult(List<String> winnerNames) {
        Delimiter delimiter = delimiterProvider.winnerNameDelimiter();
        String output = "최종 우승자 : " + String.join(delimiter.getValue(), winnerNames);

        System.out.println(output);
    }

    @Override
    public void printEmptyLine() {
        System.out.println();
    }

    private String convertToProgressOutput(CarDto car) {
        return car.name()
                + PROGRESS_SEPARATOR
                + FORWARD_INDICATOR.repeat(car.forwardDistance());
    }
}
