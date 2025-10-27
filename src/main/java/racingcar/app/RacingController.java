package racingcar.app;

import racingcar.adapter.input.InputParser;
import racingcar.domain.Car;
import racingcar.domain.CarName;
import racingcar.domain.Cars;
import racingcar.domain.Race;
import racingcar.port.NumberGenerator;
import racingcar.view.ConsoleInput;
import racingcar.view.ConsoleOutput;

import java.util.List;

public final class RacingController {
    private final ConsoleInput in; private final ConsoleOutput out; private final NumberGenerator gen;
    public RacingController(ConsoleInput in, ConsoleOutput out, NumberGenerator gen) {
        this.in = in; this.out = out; this.gen = gen;
    }
    public void run() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        List<CarName> names = InputParser.parseNames(in.readLine());
        System.out.println("시도할 횟수는 몇 회인가요?");
        int rounds = InputParser.parseRounds(in.readLine());

        Cars cars = new Cars(names.stream().map(Car::new).toList());
        Race race = new Race(cars);
        System.out.println();
        System.out.println("실행 결과");
        List<List<Car>> snaps = race.run(rounds, gen);

        for (int i = 0; i < snaps.size(); i++) {
            out.printRound(snaps.get(i));
            if (i < snaps.size() - 1)
                System.out.println();
        }
        out.printWinners(cars.winners());
    }
}