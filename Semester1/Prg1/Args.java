public class Args {
  public static void main(String[] args) {

    if (args.length <= 0)
      return;

    System.out.println("The factorial of " + args[0] + " is " + factorial(Integer.parseInt(args[0])));

  }

  public static int factorial(int x) {
    if (x <= 1)
      return 1;
    return x * factorial(--x);

  }
}
