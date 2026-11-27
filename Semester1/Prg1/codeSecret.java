import java.util.Arrays;

public class codeSecret {

  static final int MAX_ATTEMPTS = 10;

  public static void main(String[] args) {

    int[] secret = { 1, 2, 3, 4 };
    int[] guess = new int[secret.length];

    int attempts = 0;
    int wellPlaced = 0;

    // Stop early if found, or after MAX_ATTEMPTS propositions
    while ((attempts < MAX_ATTEMPTS) && (wellPlaced < secret.length)) {
      wellPlaced = 0;
      attempts++;

      // Fixed number of digits per guess
      for (int i = 0; i < guess.length; i++) {
        guess[i] = Integer.parseInt(IO.readln("Chiffre " + (i + 1) + " : "));

        if (secret[i] == guess[i]) {
          wellPlaced++;
        }
      }

      // display results
      System.out.println(
          Arrays.toString(guess) + " : " + wellPlaced
              + " bien placé" + (wellPlaced > 1 ? "s" : ""));
    }

    

  }
}
