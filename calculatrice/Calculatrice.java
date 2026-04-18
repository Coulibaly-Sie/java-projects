import java.util.*;

public class Calculatrice {

    // historique des 10 derniers calculs
    private ArrayList<String> historique = new ArrayList<>();

    private void ajouterHistorique(String calcul) {
        if (historique.size() >= 10) {
            historique.remove(0); // enlève le plus vieux
        }
        historique.add(calcul);
    }

    private void afficherHistorique() {
        if (historique.isEmpty()) {
            System.out.println("Historique vide.");
            return;
        }
        System.out.println("=== Historique ===");
        for (int i = 0; i < historique.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + historique.get(i));
        }
    }

    private double lireNombre(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrée invalide, réessaie.");
            }
        }
    }

    public void lancer() {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Calculatrice ===");

        boolean running = true;
        while (running) {
            System.out.println("\n1. Addition (+)");
            System.out.println("2. Soustraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Puissance (x^n)");
            System.out.println("6. Racine carrée");
            System.out.println("7. Voir historique");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");

            String choix = sc.nextLine().trim();
            double a, b, result;
            String entry;

            switch (choix) {
                case "1":
                    a = lireNombre(sc, "a = ");
                    b = lireNombre(sc, "b = ");
                    result = a + b;
                    entry = a + " + " + b + " = " + result;
                    System.out.println("Résultat : " + result);
                    ajouterHistorique(entry);
                    break;
                case "2":
                    a = lireNombre(sc, "a = ");
                    b = lireNombre(sc, "b = ");
                    result = a - b;
                    entry = a + " - " + b + " = " + result;
                    System.out.println("Résultat : " + result);
                    ajouterHistorique(entry);
                    break;
                case "3":
                    a = lireNombre(sc, "a = ");
                    b = lireNombre(sc, "b = ");
                    result = a * b;
                    entry = a + " * " + b + " = " + result;
                    System.out.println("Résultat : " + result);
                    ajouterHistorique(entry);
                    break;
                case "4":
                    a = lireNombre(sc, "a = ");
                    b = lireNombre(sc, "b = ");
                    if (b == 0) {
                        System.out.println("Division par zéro impossible.");
                        break;
                    }
                    result = a / b;
                    entry = a + " / " + b + " = " + result;
                    System.out.println("Résultat : " + result);
                    ajouterHistorique(entry);
                    break;
                case "5":
                    a = lireNombre(sc, "base = ");
                    b = lireNombre(sc, "exposant = ");
                    result = Math.pow(a, b);
                    entry = a + "^" + b + " = " + result;
                    System.out.println("Résultat : " + result);
                    ajouterHistorique(entry);
                    break;
                case "6":
                    a = lireNombre(sc, "nombre = ");
                    if (a < 0) {
                        System.out.println("Racine carrée d'un négatif non définie.");
                        break;
                    }
                    result = Math.sqrt(a);
                    entry = "sqrt(" + a + ") = " + result;
                    System.out.println("Résultat : " + result);
                    ajouterHistorique(entry);
                    break;
                case "7":
                    afficherHistorique();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Option inconnue.");
            }
        }
        sc.close();
        System.out.println("Bye !");
    }

    public static void main(String[] args) {
        new Calculatrice().lancer();
    }
}
