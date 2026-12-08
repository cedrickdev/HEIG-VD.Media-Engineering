
public class playground {

  public static void main(String[] args) {
  
    try {
      int a = Integer.parseInt(IO.readln("Entrez un chiffre : "));
      System.out.println("Vous avez entré : " + a);
    } catch (NumberFormatException e) {
      System.out.println(" Erreur : " + e.getMessage() );
    }
     
  }

     
  }


