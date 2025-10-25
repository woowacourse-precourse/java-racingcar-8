package racingcar.application.service.game;

import racingcar.application.service.car.CarService;
import racingcar.domain.car.Car;
import racingcar.domain.game.Game;
import racingcar.domain.game.MoveRule;
import racingcar.infrastructure.GameRandom;

import java.util.List;

public class GameService {

    private final CarService carService;
    private final GameRandom gameRandom;

    public GameService(CarService carService, GameRandom gameRandom) {
        this.carService = carService;
        this.gameRandom = gameRandom;
    }

    public Game create(List<String> carNameList, MoveRule moveRule) {
        List<Car> carList = carService.create(carNameList);

        Game game = Game.of(carList, moveRule);

        return game;
    }

    /**
     * 특정 Game 객체를 받아 시도 횟수만큼 게임을 진행하고,
     * 모든 라운드가 완료된 최종 Game 객체를 반환합니다.
     * @param game 이어서 진행할 Game 객체
     * @param attemptCount 시도할 횟수
     * @return 모든 라운드가 완료된 최종 Game 객체
     */
    public Game gameStart(Game game, int attemptCount) {
        for (int i = 0; i < attemptCount; i++) {
            game.playRound(gameRandom);

            game.recordSnapShot();
        }

        return game;
    }

    /**
     * 자동차 이름 리스트와 움직임 규칙을 받아 시도 횟수만큼 게임을 진행하고,
     * 모든 라운드가 완료된 최종 Game 객체를 반환합니다.
     * @param carNameList 게임에 사용할 자동차 이름 리스트
     * @param moveRule 자동차 움직임 규칙
     * @param attemptCount 시도할 횟수
     * @return 모든 라운드가 완료된 최종 Game 객체
     */
    public Game gameStart(List<String> carNameList, MoveRule moveRule, int attemptCount) {
        Game game = create(carNameList, moveRule);

        game = gameStart(game, attemptCount);

        return game;
    }

    /**
     * 자동차 이름 리스트를 받아 시도 횟수만큼 게임을 진행하고,
     * 모든 라운드가 완료된 최종 Game 객체를 반환합니다.
     * @param carNameList 게임에 사용할 자동차 이름 리스트
     * @param attemptCount 시도할 횟수
     * @return 모든 라운드가 완료된 최종 Game 객체
     */
    public Game gameStart(List<String> carNameList, int attemptCount) {
        MoveRule moveRule = MoveRule.ofDefault();

        Game game = create(carNameList, moveRule);

        game = gameStart(game, attemptCount);

        return game;
    }
}
