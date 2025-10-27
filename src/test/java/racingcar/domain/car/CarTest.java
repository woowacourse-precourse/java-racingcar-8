package racingcar.domain.car;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.List;

@DisplayName("자동차 테스트")
public class CarTest {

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
    @DisplayName("자동차 진행 결과를 비교한다.")
    public void testTryToMoveMethod() {
        String input = "car1,car2,car3";
        List<Car> carGroup = carFactory.createCarGroup(input);

        for(Car car : carGroup) {
            car.tryToMove();
            System.out.println(car);
        }

        List<String> list = output().lines().toList();
        for(int i = 0 ; i < carGroup.size() ; i++) {
            String line = list.get(i);
            Car car = carGroup.get(i);
            Assertions.assertThat(line).contains(car.toString());
        }
    }

}
