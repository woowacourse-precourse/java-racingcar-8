package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class RandomGenerator
{
    public int[] returnArray(int input)
    {
        int[] result = new int[input];
        for (int i = 0; i < input; i++)
        {
            result[i] = Randoms.pickNumberInRange(0, 9);
        }
        return result;
    }
}
