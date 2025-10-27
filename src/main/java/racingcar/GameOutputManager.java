package racingcar;

import java.util.List;

public class GameOutputManager {
	private static GameOutputManager gameOutputManager = new GameOutputManager();
	
	private GameOutputManager() {}
	
	public static GameOutputManager getOutputManger() {
		return gameOutputManager;
	}
	
	public void printMoveResult(String[] carName, int[] moveCnt) {
		int length = carName.length;
		
		String result;
		for(int i = 0; i < length; i++) {
			result = carName[i] + " : ";
			for(int j = 0; j < moveCnt[i]; j++) {
				result += "-";
			}
			System.out.println(result);
		}
		
		System.out.println();
	}
	
	public void printFinalResult(List<String> winners) {
		String result = String.join(", ", winners);
		System.out.println("최종 우승자 : " + result);
	}
}
