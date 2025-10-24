package racingcar;

import camp.nextstep.edu.missionutils.Console;
import racingcar.car.RandomAccelerateCar;
import racingcar.io.CliWriter;
import racingcar.parser.CarNameParser;
import racingcar.parser.TryCountParser;

import java.util.List;

public class CliRunner {
    public static void run() {
        CliWriter writer = new CliWriter();

        writer.askForCarNames();
        String carNamesText = Console.readLine();
        writer.askForTryCount();
        String tryCountText = Console.readLine();
        Console.close();
        writer.printNewLine();

        List<RandomAccelerateCar> randomAccelerateCars = CarNameParser.parse(carNamesText).stream()
                .map(RandomAccelerateCar::create)
                .toList();

        Race race = Race.builder()
                .addCars(randomAccelerateCars)
                .setTryCount(TryCountParser.parse(tryCountText))
                .setWriter(writer)
                .build();

        race.start();
    }
}
