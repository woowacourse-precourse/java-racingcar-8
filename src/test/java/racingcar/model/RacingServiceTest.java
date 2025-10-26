package racingcar.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RacingServiceTest {

    RacingService racingService = new RacingService();

    @Test
    void Should_ReturnCarListCorrectly_When_InitAndGetCarList() {
        // given
        List<String> carNameList = List.of("aaa", "bbb", "ccc");

        // when
        racingService.initCarList(carNameList);

        // then
        assertThat(racingService.getCarList())
                .extracting("name")
                .containsExactly("aaa", "bbb", "ccc");
    }

    @Test
    void Should_ForwardOrStayIndividually_When_Race() {
        // given
        List<Car> carList = List.of(
                new Car("aaa"),
                new Car("bbb"),
                new Car("ccc")
        );
        racingService.setCarList(carList);

        // when
        racingService.race();

        // then
        assertThat(racingService.getCarList())
                .extracting("forwardCount")
                .allSatisfy(forwardCount ->
                        assertThat(forwardCount).isIn(0, 1)
                );
    }

    @Test
    void Should_ReturnMaxForwardCountCorrectly_When_FindMaxForwardCount() {
        // given
        List<Car> carList = List.of(
                new Car("aaa", 1),
                new Car("bbb", 2),
                new Car("ccc", 3) // maxForwardCount 가짐
        );
        racingService.setCarList(carList);

        // when
        Integer maxForwardCount = racingService.findMaxForwardCount();

        // then
        assertThat(maxForwardCount).isEqualTo(3);
    }

    @Test
    void Should_ReturnOneWinnerExactly_When_FindWinners() {
        // given
        List<Car> carList = List.of(
                new Car("aaa", 3), // 우승자
                new Car("bbb", 2),
                new Car("ccc", 1)
        );
        racingService.setCarList(carList);

        // when
        List<String> winners = racingService.findWinners(3);

        // then
        assertThat(winners).containsExactly("aaa");
    }

    @Test
    void Should_ReturnAllOfWinners_When_FindWinners() {
        // given
        List<Car> carList = List.of(
                new Car("aaa", 1),
                new Car("bbb", 2), // 우승자
                new Car("ccc", 2)  // 우승자
        );
        racingService.setCarList(carList);

        // when
        List<String> winners = racingService.findWinners(2);

        // then
        assertThat(winners).containsExactly("bbb", "ccc");
    }
}