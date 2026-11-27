import java.util.Arrays;
public class avgarrays {
  
  public static void main(String[] args) {

    int count = Integer.parseInt(IO.readln("Enter the number of notes  : "));
    double[] grades = new double[count];
    System.out.println(Arrays.toString(grades));

    for (int i = 0; i < grades.length; i++) {
      grades[i] = Double.parseDouble(IO.readln("Enter note " + (i + 1) + " : "));
    }

    System.out.println(Arrays.toString(grades));
    System.out.println("The average is : " + average(grades));

  }

  public static double average(double[] tab) {

    if (tab.length == 0)
      return 0.0;
    double sum = 0;
    for (double i : tab) {
      sum += i;
    }
    double average = sum / tab.length;
    return average ;
  }
}