package racingcar;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현    	
    	UserInputManager im = UserInputManager.getInputManager();    	
    	String[] userList = im.carInput();
    	int moveCnt = im.moveCntInput();
    	
    	GameManager gm = new GameManager(userList, moveCnt);
    	gm.startGame();
    	gm.endGame();
    }
}
