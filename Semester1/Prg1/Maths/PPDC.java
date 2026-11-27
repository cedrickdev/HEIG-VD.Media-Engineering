package Maths;

public class PPDC {


  public static int ppdc(int first, int second) {
    
    int res = 0;
    while (first != 0 && second != 0) {
      if (first >= second) {
        first = first % second;
      } else {
        second = second % first;
      }

      if (first == 0) {
        res = second;
      } else
        res = first;

    }
    
    return res;

  }

  public static void main(String[] args) {

    int a = ppdc(18, 12);

    System.out.println("Le ppdc est : " + a);
    
  }
}
