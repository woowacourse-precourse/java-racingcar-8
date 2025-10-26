package racingcar.model.server;

import racingcar.model.game.Games;

/**
 * 게임 서버의 표준을 정의한다.
 * 각 회사의 게임 서버는 이 클래스를 상속받아서 구현해야한다.
 */
public abstract class GameServer {
    /**
     * 실행할 게임을 입력 받는다.
     * @param game 실행할 게임
     * @return 실행할 게임 객체
     */
    public abstract Games chooseGame(String game);

    /**
     * 해당 게임을 실행한다.
     * @param game 실행할 게임
     */
    public void execute(String game) {
        Games games = chooseGame(game);

        if (game != null) {
            games.RunGame();
        }
    }
}
