package racingcar;

import camp.nextstep.edu.missionutils.Console;
import racingcar.car.Car;
import racingcar.car.RandomAccelerateCar;
import racingcar.io.Writer;
import racingcar.parser.CarNameParser;

import java.util.List;

/**
 * 커멘트 라인 인터페이스를 통해 차 객체 생성
 */
public class CliCarCreator {
    private final Writer writer;

    public CliCarCreator(Writer writer) {
        this.writer = writer;
    }

    public List<RandomAccelerateCar> createRandomAccelerateCarsFromInput() {
        writer.askForCarNames();
        String carNamesText = Console.readLine();
        return CarNameParser.parse(carNamesText).stream()
                .map(RandomAccelerateCar::create)
                .toList();
    }
}
