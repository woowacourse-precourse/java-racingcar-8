package racingcar;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class PrintTest {

	@Test
	void 거리가_0이면_대시없이_표시() {
		Car car = new Car("pobi");
		String line = car.toString();
		assertThat(line).isEqualTo("pobi : ");
	}

	@Test
	void 거리가_3이면_대시3개로_표시() {
		Car car = new Car("pobi");
		car.move(() -> true);
		car.move(() -> true);
		car.move(() -> true);
		String line = car.toString();
		assertThat(line).isEqualTo("pobi : ---");
	}
}
