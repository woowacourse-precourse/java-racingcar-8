package game;

import java.util.List;

public interface Game<T> {
    void execute();
    List<T> generatePlayers(String[] names);
    List<String> getWinnerNames(List<T> players);
}
