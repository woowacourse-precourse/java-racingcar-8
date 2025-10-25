package racingcar.domain.round;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.car.Car;
import racingcar.domain.car.CarFactory;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.List;

@DisplayName("게임 라운드 테스트")
public class RoundTest {

    public CarFactory carFactory = new CarFactory();
    private PrintStream standardOut;
    private OutputStream captor;

    protected final String output() {
        return this.captor.toString();
    }

    @BeforeEach
    protected final void init() {
        this.standardOut = System.out;
        this.captor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(this.captor));
    }

    @AfterEach
    protected final void printOutput() {
        System.setOut(this.standardOut);
        System.out.println(this.output());
    }

    @Test
    @DisplayName("매 라운드 실행결과 출력내용을 테스트한다.")
    public void testRoundToResultMethod() {
        String input = "car1,car2,car3";
        List<Car> carGroup = carFactory.createCarGroup(input);
        Round round = Round.from(carGroup);

        int gameRound = 3;
        for(int i = 0; i < gameRound; i++) {
            round.start();
            System.out.println(round.toResult());
        }

        List<String> lines = output().lines().toList();
        for (int i = 0; i < carGroup.size() * gameRound; i++) {
            String line = lines.get(i);
            Car car = carGroup.get(i % gameRound);
            Assertions.assertThat(line).contains(car.toCarName());
        }
    }

}
