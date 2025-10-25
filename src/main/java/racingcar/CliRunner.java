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

        CliCarCreator carCreator = new CliCarCreator(writer);
        List<RandomAccelerateCar> cars = carCreator.createRandomAccelerateCarsFromInput();

        writer.askForTryCount();
        String tryCountText = Console.readLine();
        writer.printNewLine();

        Race race = Race.builder()
                .addCars(cars)
                .setTryCount(TryCountParser.parse(tryCountText))
                .setWriter(writer)
                .build();

        race.start();
    }
}
