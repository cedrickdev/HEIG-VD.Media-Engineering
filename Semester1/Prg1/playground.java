import java.util.Arrays;

public class playground {

  public static void main(String[] args) {

    System.out.println("Welcome");
    do {

      int[] tab = new int[5];
      for (int i = 0; i <= 4; i++) {
        tab[i] = Integer.parseInt(IO.readln("Enter value " + (i + 1) + " : "));
      }
      System.out.println(Arrays.toString(tab));

    } while (askReplay());
  }

  
}
