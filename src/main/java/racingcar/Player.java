package racingcar;

public class Player {
  private String name;
  private int position;

  public Player(String name) {
    this.name = name;
    this.position = 0;
  }

  public void move() {
    this.position++;
  }

  public int getPosition() {
    return this.position;
  }

  public String getName() {
    return this.name;
  }
}
