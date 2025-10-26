package racingcar.view;

import racingcar.domain.CarDto;

import java.util.List;

public class OutputView {

    public static final String MOVE_RESULT_COMMENT = "실행 결과";

    public void moveResult(List<CarDto> carDtos) {
        carDtos.forEach(carDto -> {
                    String moveLine = getMoveLine(carDto.getCarMoveCount());
                    System.out.println(carDto.getCarName() + " : " + moveLine);
                });

        System.out.println();
    }

    public void winner(List<CarDto> cars) {

        List<String> winners = cars.stream().map(CarDto::getCarName).toList();

        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }

    private String getMoveLine(int moveCount) {
        return "-".repeat(Math.max(0, moveCount));
    }

}
