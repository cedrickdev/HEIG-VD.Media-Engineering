
public class Exercice1 {
    public static void main(String[] args) {

        String prenom = "cedrick";
        int age = 25;
        double taille = 1.85;

        System.out.println("Votre prenom c'est " + prenom);
        System.out.println("Vous avez " + age + "ans");
        System.out.println("Votre faites " + taille + "cm");

        System.out.println(0.1 + 0.2);

        double noteMaths = 4.6;
        double noteAnglais = 5.6;
        double noteProg = 6;

        double moyenne = (noteMaths + noteAnglais + noteProg) / 3;

        System.out.println("la moyenne c'est " + moyenne);

        System.out.println("La valeur max d'un integer c'est " + Integer.MAX_VALUE);

        final double MAX_GRADE = 4.0;

        int totalMinutes = 135;
        int hours = totalMinutes / 60;
        int minutes = totalMinutes % 60;

        IO.println("Il reste " + hours + " h " + minutes + " min");

    }
}
