

public class programme4 {
  
    public static double computeAverage(double grade1, double grade2) {
      double average = (grade1 + grade2) / 2;
      return average;
    }

    public static void main(String[] args) {
      double average = computeAverage(4.5, 5.0);
      System.out.println(average);
    }
  
}
