import java.util.ArrayList;

public class javaArrayLists {
  public static void main(String[] args) {
   
    ArrayList<String> array = new ArrayList<>();

    array.add("cameroun");
    array.add("Limbe");
    array.add("Bafoussam");
    array.add("Yde");
    array.add("Dla");

    array.set(1, "Heyy");

    String res = (String) array.get(1);

    System.out.println(res);
    array.remove(0);
    System.out.println(array.size());

  }

}
