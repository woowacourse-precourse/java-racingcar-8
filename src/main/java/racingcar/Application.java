package racingcar;

import racingcar.model.server.GameServer;
import racingcar.model.server.WoowaGameServer;

public class Application {
    public static void main(String[] args) {
        // Woowa(우아한형제들 회사의) 게임 서버 객체를 초기화한다 (불러온다).
        GameServer gameServer = new WoowaGameServer();
        // '자동차 경주' 게임을 실행한다.
        gameServer.execute(GAME_OF_CAR_RACE);
    }

    // 추후 다른 게임들도 추가 가능하다.
    // e.g., 철권, 테트리스, 오목 etc.
    public static final String GAME_OF_CAR_RACE = "CarRace";
}
