package method;

public class PrintWinner {

  private final MakeWinner makeWinner;

  public PrintWinner(MakeWinner makeWinner) {
    this.makeWinner = makeWinner;
  }

  public void PrintWinnerList() {
    System.out.println("최종 우승자 : " + makeWinner.getWinnerList());
  }
}
