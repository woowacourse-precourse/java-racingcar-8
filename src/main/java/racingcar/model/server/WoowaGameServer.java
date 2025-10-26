package racingcar.model.server;

import racingcar.model.game.Games;
import racingcar.model.game.WoowaCarRace;

/**
 * '우아한형제들' 회사의 게임 서버를 정의한다.
 * 실행할 게임명(String game)을 입력 받아서, 해당 게임을 실행하도록 overriding 되었다.
 */
public class WoowaGameServer extends GameServer {
    public static final String GAME_OF_CAR_RACE = "CarRace";

    /**
     * 사용자의 입력을 받아서 실행할 게임에 대한 객체를 반환한다.
     *
     * @param game 실행할 게임
     * @return 선택된 게임 객체
     */
    @Override
    public Games chooseGame(String game) {
        if (game.equals(GAME_OF_CAR_RACE)) {
            return new WoowaCarRace();
        }
        return null;
    }
}
