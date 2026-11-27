
public class atelier7 {

    public static void main(String[] args) {

        final String FIZZ = "Fizz";
        final String BUZZ = "Buzz";
        final String FIZZBUZZ = "FizzBuzz";

        for (int i = 1; i <= 15; i++) {

            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println(FIZZBUZZ);

            } else if (i % 3 == 0) {
                System.out.println(FIZZ);

            } else if (i % 5 == 0) {
                System.out.println(BUZZ);

            } else {
                System.out.println(i);
            }
        }
    }
}
