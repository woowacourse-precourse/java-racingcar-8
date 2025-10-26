package racingcar.adapter;

import racingcar.domain.CarRecordDto;

import java.util.ArrayList;
import java.util.List;

public class ConsoleOutputHandler {
    public void printResult(List<CarRecordDto> result) {
        System.out.println("\n실행 결과");
        for (int i = 0; i < result.get(0).positions().size(); i++) {
            for (CarRecordDto carRecordDto : result) {
                Integer currentPosition = carRecordDto.positions().get(i);
                System.out.println(carRecordDto.carName() + " : " + "-".repeat(currentPosition));
            }
            System.out.println();
        }
    }

    public void printWinner(List<CarRecordDto> result) {
        int maxPosition = result.stream()
                .mapToInt(dto -> dto.positions().getLast())
                .max()
                .orElseThrow();

        List<String> winners = result.stream()
                .filter(dto -> dto.positions().getLast() == maxPosition)
                .map(CarRecordDto::carName)
                .toList();

        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
