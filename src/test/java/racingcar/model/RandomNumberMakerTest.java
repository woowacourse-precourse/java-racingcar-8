package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class RandomNumberMakerTest {

    @DisplayName("0 ~ 9 사이의 랜덤 숫자 생성")
    @Test
    void checkRandomNumberRange() {
        RandomNumberMaker randomNumberMaker = new RandomNumberMaker();
        int randomNumber = randomNumberMaker.getRandomNumber();
        assertThat(randomNumber >= 0 && randomNumber <= 9);
    }
}
