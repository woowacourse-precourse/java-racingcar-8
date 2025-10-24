package racingcar;

public class StringUtils {

    public static String[] split(String string, String regex) {
        String[] strList = string.split(regex);
        if (!isValid(strList))
            throw new IllegalArgumentException("이름은 5자 이하여야 합니다.");

        return strList;
    }

    private static boolean isValid(String[] strList) {
        for (String str : strList) {
            if (str.length() > 5) {
                return false;
            }
        }
        return true;
    }

    private static boolean isNumeric(String str) {
        return str.matches("\\d+");
    }

    public static Integer convertStringToInteger(String string) {
        if (!isNumeric(string))
            throw new IllegalArgumentException("정수를 입력해주세요. ex) 5 ");

        return Integer.parseInt(string);
    }

}
