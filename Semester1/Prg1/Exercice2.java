
public class Exercice2 {
    public static void main(String[] args) {

        int n = 0;
        String name = IO.readln("Entrez votre nom ");
        while (n < 5) {
            
            double note1 = Double.parseDouble(IO.readln("Entrez la premiére note "));
            double note2 = Double.parseDouble(IO.readln("Entrez la deuxième note "));

            double average = (note1 + note2) / 2;
   
            System.out.printf(" %s a obtenu %.1f  de moyenne %n", name, average);
            
        }

    }
}
