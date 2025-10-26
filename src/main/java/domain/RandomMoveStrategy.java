package domain;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomMoveStrategy implements MoveStartegy{

    public boolean movable(){
        if(Randoms.pickNumberInRange(0,9) > 3){
            return true;
        }
        return false;
    }
}
