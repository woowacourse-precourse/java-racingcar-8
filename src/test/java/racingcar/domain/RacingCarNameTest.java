package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

public class RacingCarNameTest {
    @Test
    public void 양끝_공백을_제외한_길이가_1이상_5이하이면_생성된다() {
        // given
        String name = "pobi";

        // when & then
        Assertions.assertThatNoException().isThrownBy(() -> RacingCarName.from(name));
    }

    @Test
    public void 이름이_1자_미만이면_예외가_발생한다() {
        // given
        String emptyName = "  ";

        assertThatThrownBy(() -> RacingCarName.from(emptyName)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    public void 이름은_양끝_공백이_잘린후_결정된다() {
        //given
        String name = "          a          ";
        RacingCarName target = RacingCarName.from("a");

        //when
        RacingCarName racingCarName = RacingCarName.from(name);

        // then
        assertThat(target).isEqualTo(racingCarName);
    }

    @Test
    public void 이름은_내부_공백은_허용한다() {
        //given
        String name = "a   b";
        RacingCarName target = RacingCarName.from("a   b");

        //when
        RacingCarName racingCarName = RacingCarName.from(name);

        // then
        assertThat(target).isEqualTo(racingCarName);
    }

    @Test
    public void 내부_공백을_포함한_길이가_6_이상이면_예외가_발생한다() {
        //given
        String name = "1234 5";

        // when & then
        assertThatThrownBy(() -> RacingCarName.from(name)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    public void 이름은_한국어_숫자_영어_공백만_사용_가능하다() {
        // given
        String name = "안녕!!";

        // when & then
        assertThatThrownBy(() -> RacingCarName.from(name)).isInstanceOf(IllegalArgumentException.class);
    }

}
