package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;

import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarUnitTest extends NsTest {

	/*
	 * 자동차는 이름을 가진다.
	 * 자동차 이름은 1자 이상 20자 이하이다.
	 * 자동차 이름은 공백문자일 수 없다.
	 * 자동차 이름은 null일 수 없다.
	 */
	@Test
	void 자동차_이름_공백이면_예외를_발생시킨다() {
		assertSimpleTest(() ->
			assertThatThrownBy(() -> new Car(""))
				.isInstanceOf(IllegalArgumentException.class)
		);
	}

	@Test
	void 자동차_이름_공백문자일_수_없다() {
		assertSimpleTest(() ->
			assertThatThrownBy(() -> new Car("      "))
				.isInstanceOf(IllegalArgumentException.class)
		);
	}

	@Test
	void 자동차_이름_20자_초과하면_예외를_발생시킨다() {
		assertSimpleTest(() ->
			assertThatThrownBy(() -> new Car("abcdefghijklmnopqrstu"))
				.isInstanceOf(IllegalArgumentException.class)
		);
	}

	// 자동차 이름이 공백문자 예외
	@Test
	void 자동차_이름_null이면_예외를_발생시킨다() {
		assertSimpleTest(() ->
			assertThatThrownBy(() -> new Car(null))
				.isInstanceOf(IllegalArgumentException.class)
		);
	}

	@Test
	void 자동차_이름_1자_이상_20자_이하이면_예외를_발생시키지_않는다() {
		assertSimpleTest(() -> {
			new Car("a");
			new Car("abcdefghijabcdefghij");
		});
	}

	/*
	 * 자동차는 전진할 수 있다.
	 * 자동차는 임계값 이상일 때 전진한다.
	 * 자동차는 임계값 미만일 때 움직이지 않는다.
	 */
	final int THRESHOLD = 4;

	@Test
	void 자동차_전진_테스트() {
		assertSimpleTest(() -> {
			Car car = new Car("pobi");
			car.move(new ThresholdMoveStrategy(THRESHOLD, 4));
			assertThat(car.getPosition()).isEqualTo(1);
		});
	}

	@Test
	void 자동차_정지_테스트() {
		assertSimpleTest(() -> {
			Car car = new Car("pobi");
			car.move(new ThresholdMoveStrategy(THRESHOLD, 3));
			assertThat(car.getPosition()).isEqualTo(0);
		});
	}

	@Test
	void 난수_4_이상이면_전진_3_이하면_정지() {
		assertRandomNumberInRangeTest(() -> {
			Car car = new Car("pobi");
			car.moveWithRandom(4);
			assertThat(car.getPosition()).isEqualTo(1);

			car.moveWithRandom(4);
			assertThat(car.getPosition()).isEqualTo(1);
		}, 4, 3);
	}

	@Override
	public void runMain() {
		Application.main(new String[] {});
	}
}
