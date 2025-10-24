package racingcar.view;

import racingcar.domain.CarDto;

import java.util.List;

public class OutputView {

    public static final String MOVE_RESULT_COMMENT = "실행 결과";

    public void moveResult(List<CarDto> carDtos) {
        for (CarDto car : carDtos) {
            String moveLine = getMoveLine(car.getCarMoveCount());
            System.out.println(car.getCarName() + " : " + moveLine);
        }
        System.out.println();
    }

    public void winner(List<CarDto> cars) {

        List<String> winners = cars.stream().map(CarDto::getCarName).toList();

        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }

    private String getMoveLine(int moveCount) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < moveCount; i++) {
            builder.append("-");
        }
        return builder.toString();
    }

}
