package racingcar;

public class Position {

    private int position;

    public Position() {
        this.position = 0;
    }

    public void goForward() {
        if (canGoForward()) {
            position++;
        }
    }

    private boolean canGoForward() {
        return position < Integer.MAX_VALUE;
    }

    public int getInt() {
        return position;
    }

}
