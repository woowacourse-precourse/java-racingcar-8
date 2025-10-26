package racingcar;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class CarOperateTest {

    CarOperate carOperate = new CarOperate();

    @Test
    void 빈_문자열이_들어오면_예외가_발생한다() {
        String[] names = {""};

        assertThatThrownBy(() -> carOperate.validateCarNames(names))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이름_길이가_6_이상이면_예외가_발생한다() {
        String[] names = {"abcdef"};

        assertThatThrownBy(() -> carOperate.validateCarNames(names))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 숫자가_포함되면_예외가_발생한다() {
        String[] names = {"car1"};

        assertThatThrownBy(() -> carOperate.validateCarNames(names))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 정상적인_이름이면_예외가_발생하지_않는다() {
        String[] names = {"pobi", "woni"};
        carOperate.validateCarNames(names); // 예외 발생 안하면 성공
    }

    @Test
    void 가장_멀리_간_자동차가_우승자이다() {
        Car car1 = new Car(); car1.setName("pobi");
        Car car2 = new Car(); car2.setName("woni");

        car1.move();
        car1.move(); // pobi 2칸
        car2.move(); // woni 1칸

        int maxDistance = Math.max(car1.getState(), car2.getState());

        assertThat(maxDistance).isEqualTo(2);
    }
    @Test
    void 공동_우승이_가능하다() {
        Car car1 = new Car(); car1.setName("pobi");
        Car car2 = new Car(); car2.setName("woni");

        car1.move();
        car2.move();

        assertThat(car1.getState()).isEqualTo(car2.getState());
    }



}
