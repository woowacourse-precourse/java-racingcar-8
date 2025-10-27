package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.*;

public class GameManager {
	String[] userArr;
	int userCnt, moveCnt;
	int[] moveData;
	
	GameManager(String[] userArr, int moveCnt) {
		this.userArr = userArr;
		this.userCnt = userArr.length;
		this.moveCnt = moveCnt;
		this.moveData = new int[userCnt];		
	}
	
	GameOutputManager om = GameOutputManager.getOutputManger();
	
	public void startGame() {
		int randomNum;		
		
		for(int game = 1; game <= moveCnt; game++) {
			for(int user = 0; user < userCnt; user++) {
				randomNum = Randoms.pickNumberInRange(0, 9);
				
				if(randomNum >= 4) {
					moveData[user]++;
				}
			}
			
			om.printMoveResult(userArr, moveData);
		}
	}
	
	public void endGame() {
		List<String> winners = new ArrayList<>();
		int maxMove = 0;
		
		for(int i = 0; i < userCnt; i++) {
			if(moveData[i] > maxMove) {
				maxMove = moveData[i];
			}
		}
		
		for(int i = 0; i < userCnt; i++) {
			if(maxMove == moveData[i]) {
				winners.add(userArr[i]);
			}
		}
		
		om.printFinalResult(winners);
	}
}
