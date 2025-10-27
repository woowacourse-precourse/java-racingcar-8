package racingcar.hexagon.application;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.adaptor.RandomDriver;
import racingcar.hexagon.domain.Car;
import racingcar.hexagon.domain.Name;
import racingcar.hexagon.domain.Names;
import racingcar.hexagon.domain.Race;
import racingcar.hexagon.domain.Turn;
import racingcar.hexagon.outbound.RaceBroadcaster;
import racingcar.hexagon.outbound.RaceInitializationProvider;

public class RacingGameServiceTest {
    private RacingGameService racingGameService;

    private final AtomicInteger initReadCount = new AtomicInteger(0);
    private final AtomicInteger productCount = new AtomicInteger(0);
    private final AtomicInteger publishStartCount = new AtomicInteger(0);
    private final AtomicInteger relayScoresCount = new AtomicInteger(0);
    private final AtomicInteger announceWinnerCount = new AtomicInteger(0);

    @BeforeEach
    void setUp() {
        Names names = new Names();
        names = names.add(new Name("John"));
        names = names.add(new Name("Arya"));

        RaceInitialization raceInit = new RaceInitialization(names, new Turn(3));

        racingGameService = new RacingGameService(
                getMockInitProvider(raceInit),
                getMockBroadcaster(),
                getMockCarFactory()
        );
    }

    @Test
    void 협력객체의_호출을_확인한다() {
        racingGameService.start();

        assertThat(initReadCount.get()).isEqualTo(1);
        assertThat(productCount.get()).isEqualTo(2);
        assertThat(publishStartCount.get()).isEqualTo(1);
        assertThat(relayScoresCount.get()).isEqualTo(3);
        assertThat(announceWinnerCount.get()).isEqualTo(1);
    }

    private RaceInitializationProvider getMockInitProvider(RaceInitialization raceInitialization) {
        return () -> {
            initReadCount.incrementAndGet();
            return raceInitialization;
        };
    }

    private RaceBroadcaster getMockBroadcaster() {
        return new RaceBroadcaster() {
            @Override
            public void announceStart() {
                publishStartCount.incrementAndGet();
            }

            @Override
            public void relayScore(Race race) {
                relayScoresCount.incrementAndGet();
            }

            @Override
            public void announceResult(Race race) {
                announceWinnerCount.incrementAndGet();
            }
        };
    }

    private CarFactory getMockCarFactory() {
        return name -> {
            productCount.incrementAndGet();
            return Car.newOf(name, new RandomDriver());
        };
    }

}
