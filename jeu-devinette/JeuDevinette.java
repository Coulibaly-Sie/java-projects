import java.util.*;

public class JeuDevinette {

    // une partie : difficulté, nb tentatives, victoire ou non
    static class ResultatPartie {
        String difficulte;
        int tentatives;
        boolean gagne;

        ResultatPartie(String difficulte, int tentatives, boolean gagne) {
            this.difficulte = difficulte;
            this.tentatives = tentatives;
            this.gagne = gagne;
        }

        @Override
        public String toString() {
            String status = gagne ? "Gagné" : "Abandonné";
            return "[" + difficulte + "] " + status + " en " + tentatives + " tentative(s)";
        }
    }

    private ArrayList<ResultatPartie> historique = new ArrayList<>();
    private Random random = new Random();

    private void jouerPartie(Scanner sc, String difficulte, int max) {
        int secret = random.nextInt(max) + 1;
        int tentatives = 0;
        boolean gagne = false;

        System.out.println("\nDifficulté : " + difficulte + " | Devine un nombre entre 1 et " + max);
        System.out.println("(tape 0 pour abandonner)");

        while (true) {
            System.out.print("Ton nombre : ");
            int guess;
            try {
                guess = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrée invalide.");
                continue;
            }

            if (guess == 0) {
                System.out.println("Partie abandonnée. Le nombre était : " + secret);
                break;
            }

            tentatives++;

            if (guess == secret) {
                System.out.println("Bravo ! Trouvé en " + tentatives + " tentative(s) !");
                gagne = true;
                break;
            } else if (guess < secret) {
                System.out.println("Trop petit !");
            } else {
                System.out.println("Trop grand !");
            }

            // petit conseil après beaucoup de tentatives
            if (tentatives == 7 && !gagne) {
                System.out.println("(astuce : il te reste peut-être à essayer entre "
                        + Math.max(1, secret - 10) + " et " + Math.min(max, secret + 10) + ")");
            }
        }

        historique.add(new ResultatPartie(difficulte, tentatives, gagne));
    }

    private void afficherStats() {
        if (historique.isEmpty()) {
            System.out.println("Aucune partie jouée.");
            return;
        }
        System.out.println("=== Historique des parties ===");
        int meilleureScore = Integer.MAX_VALUE;
        for (ResultatPartie r : historique) {
            System.out.println("  " + r);
            if (r.gagne && r.tentatives < meilleureScore) {
                meilleureScore = r.tentatives;
            }
        }
        if (meilleureScore != Integer.MAX_VALUE) {
            System.out.println("Meilleur score (moins de tentatives) : " + meilleureScore);
        }
    }

    public void lancer() {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Jeu de devinette ===");

        boolean running = true;
        while (running) {
            System.out.println("\n1. Jouer - Facile (1-50)");
            System.out.println("2. Jouer - Normal (1-100)");
            System.out.println("3. Jouer - Difficile (1-200)");
            System.out.println("4. Voir les statistiques");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");

            String choix = sc.nextLine().trim();
            switch (choix) {
                case "1":
                    jouerPartie(sc, "Facile", 50);
                    break;
                case "2":
                    jouerPartie(sc, "Normal", 100);
                    break;
                case "3":
                    jouerPartie(sc, "Difficile", 200);
                    break;
                case "4":
                    afficherStats();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Option invalide.");
            }
        }
        sc.close();
        System.out.println("À bientôt !");
    }

    public static void main(String[] args) {
        new JeuDevinette().lancer();
    }
}
