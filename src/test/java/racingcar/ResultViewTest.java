package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ResultViewTest {

    @Test
    @DisplayName("한 줄 포맷: 이름 다음에 공백-콜론-공백 후 대시 반복")
    void format_car_line() {
        Car car = new Car("pobi");
        car.moveIf(true); // pos=1
        car.moveIf(true); // pos=2
        // 기대 포맷: "pobi : --"
        assertThat(ResultView.formatCarLine(car)).isEqualTo("pobi : --");
    }

    @Test
    @DisplayName("우승자 문구: 여러 명이면 쉼표로 연결")
    void format_winners_line() {
        assertThat(ResultView.formatWinners(new String[]{"pobi", "jun"}))
                .isEqualTo("최종 우승자 : pobi, jun");
    }
}
