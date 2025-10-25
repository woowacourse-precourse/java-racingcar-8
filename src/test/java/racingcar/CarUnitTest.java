package racingcar;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarUnitTest extends NsTest {

	/* 자동차는 이름을 가진다.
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
	void 자동차_이름은_공백문자일_수_없다() {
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

	/* 자동차는 전진할 수 있다.
	*
	*/

	@Override
	public void runMain() {
		Application.main(new String[]{});
	}
}
