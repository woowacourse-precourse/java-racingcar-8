package racingcar;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
    	
    	UserInputManager im = UserInputManager.getInputManager();
    	
    	String[] userList = im.carInput();
    	int moveCnt = im.moveCntInput();
    }
}
