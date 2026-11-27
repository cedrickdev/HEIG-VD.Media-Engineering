public class sumarrays {


  public static int[] sum(int[] a, int[] b) {

    if (a.length != b.length) {
      return new int[0];
    }

    int[] result = new int[a.length];

    if (a.length == b.length) {
      for (int i = 0; i < a.length; i++) {
        for (int j = 0; j < b.length; j++) {
          result[i] = a[i] + b[i];
        }
      }
    } else {
      return new int[0];
    }

    return result;
  }

  public static void main(String[] args) {

    int[] a = { 1, 3, 4,};
    int[] b = { 1, 3, 4, 5 };
    double[] d = { 5,6,4,4.5,5.5};

    int[] c = sum(a, b);

    double sum = 0;

    for (double i : d) {
      sum += i;
    }
     
   System.out.println("Total of a : " + sum);

    for (int i : c) {
      System.out.print(i);
    }
  }

}
