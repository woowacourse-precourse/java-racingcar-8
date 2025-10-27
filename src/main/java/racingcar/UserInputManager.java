package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

public class UserInputManager {
	private static UserInputManager userInputManager = new UserInputManager();
	
	private UserInputManager() {}
	
	public static UserInputManager getInputManager() {
		return userInputManager;
	}
	
	public String[] carInput() {
		System.out.println("자동차의 이름을 입력해주세요. 구분은 쉼표(,)로 가능하며 공백은 제거됩니다.");
		String input = Console.readLine();
		
		String[] nameArr = input.split(",");
		
		for(int i = 0; i < nameArr.length; i++) {
			if(nameArr[i].length() > 5) {
				throw new IllegalArgumentException("하나의 자동차 이름은 5자 이하로 설정 가능합니다.");
			}
			
			nameArr[i] = nameArr[i].replaceAll(" ", "");
		}
		
		return nameArr;
	}
	
	public int moveCntInput() {
		System.out.println("경기 진행 횟수를 숫자로 입력해주세요.");
		String input = Console.readLine();
		
		int moveCnt = 0;
		try {
			moveCnt = Integer.parseInt(input);			
		} catch(NumberFormatException e) {
			throw new IllegalArgumentException("숫자를 입력해주세요.");
		}
		
		return moveCnt;
	}
}
