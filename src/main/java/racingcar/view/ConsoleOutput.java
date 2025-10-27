package racingcar.view;

import java.util.List;
import java.util.stream.IntStream;
import racingcar.model.Car;

public class ConsoleOutput {

    public void printResultOutputNotice() {
        System.out.println();
        System.out.println("실행 결과");
    }

    /*
    (출력 예시)
    pobi : -
    woni :
    jun : -
     */
    public void printAllCarMovedDist(List<Car> cars) {
        cars.forEach(car -> {
            printSingleCarMovedDist(car.getName(), car.getDist());
            System.out.println();
        });
        System.out.println();
    }

    private void printSingleCarMovedDist(String name, int dist) {
        System.out.print(name + " : ");
        IntStream.range(0, dist)
                .forEach(i -> System.out.print("-"));
    }

    /*
    (출력 예시)
    최종 우승자 : pobi, jun
     */
    public void printFinalWinner(List<String> names) {
        System.out.print("최종 우승자 : ");
        IntStream.range(0, names.size())
                .forEach(i -> {
                    System.out.print(names.get(i));
                    if (i < names.size() - 1) {
                        System.out.print(", ");
                    }
                });
    }
}
