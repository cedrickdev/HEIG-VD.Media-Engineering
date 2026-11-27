package Maths;

public class exo11 {

  public static void divise(int divisor, int divident) {
    if (divident % divisor == 0) {
      System.out.println(divisor + " divise " + divident);
    } else {
      System.out.println(divisor + " ne divise pas " + divident);
    }
  }

  public static boolean estpremier(int number) {

    if (number < 2) {
      return false;
    }

    for (int i = 2; i < number; i++) {
      if (number % i == 0) {
        return false;
      }

    }
    return true;

  }

  public static int nbrepremier(int number) {

    if (number < 2) {
      return 0;
    }

    int count = 0;

    if (estpremier(number)) {

    }
    count++;

    return count;

  }

  public static void main(String[] args) {

    int n = Integer.parseInt(IO.readln("Entrer une valeur : "));

    if (estpremier(n)) {
      System.out.println(n + " est un nombre premier ");
      System.out.println(n + " contient " + nbrepremier(n) + " nombre" + (nbrepremier(n) > 1 ? "s" : ""));
    } else {
      System.out.println(n + " n'est pas un nombre premier ");
    }

  }
}
