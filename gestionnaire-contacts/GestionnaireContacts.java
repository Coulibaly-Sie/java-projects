import java.util.*;
import java.io.*;

public class GestionnaireContacts {

    private ArrayList<Contact> contacts = new ArrayList<>();
    private static final String FICHIER = "contacts.txt";

    public void ajouterContact(Contact c) {
        contacts.add(c);
        System.out.println("Contact ajouté : " + c);
    }

    public void afficherTous() {
        if (contacts.isEmpty()) {
            System.out.println("Aucun contact enregistré.");
            return;
        }
        System.out.println("=== Liste des contacts (" + contacts.size() + ") ===");
        for (int i = 0; i < contacts.size(); i++) {
            System.out.println("[" + i + "] " + contacts.get(i));
        }
    }

    // recherche par nom ou prénom (insensible à la casse)
    public void rechercherContact(String query) {
        boolean trouve = false;
        for (Contact c : contacts) {
            if (c.getNom().equalsIgnoreCase(query) || c.getPrenom().equalsIgnoreCase(query)) {
                System.out.println("Trouvé : " + c);
                trouve = true;
            }
        }
        if (!trouve) System.out.println("Aucun contact trouvé pour : " + query);
    }

    public void supprimerContact(int index) {
        if (index < 0 || index >= contacts.size()) {
            System.out.println("Index invalide.");
            return;
        }
        Contact removed = contacts.remove(index);
        System.out.println("Contact supprimé : " + removed);
    }

    public void sauvegarder() {
        try {
            FileWriter fw = new FileWriter(FICHIER);
            for (Contact c : contacts) {
                fw.write(c.toFileLine() + "\n");
            }
            fw.close();
            System.out.println("Contacts sauvegardés dans " + FICHIER);
        } catch (IOException e) {
            System.out.println("Erreur sauvegarde : " + e.getMessage());
        }
    }

    public void charger() {
        File f = new File(FICHIER);
        if (!f.exists()) {
            System.out.println("Pas de fichier de sauvegarde trouvé.");
            return;
        }
        try {
            Scanner sc = new Scanner(f);
            contacts.clear();
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (!line.isEmpty()) {
                    Contact c = Contact.fromFileLine(line);
                    if (c != null) contacts.add(c);
                }
            }
            sc.close();
            System.out.println(contacts.size() + " contact(s) chargé(s).");
        } catch (IOException e) {
            System.out.println("Erreur chargement : " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        GestionnaireContacts gestionnaire = new GestionnaireContacts();
        Scanner sc = new Scanner(System.in);

        // charger au démarrage si le fichier existe
        gestionnaire.charger();

        boolean running = true;
        while (running) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Ajouter un contact");
            System.out.println("2. Afficher tous les contacts");
            System.out.println("3. Rechercher un contact");
            System.out.println("4. Supprimer un contact");
            System.out.println("5. Sauvegarder");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");

            String choix = sc.nextLine().trim();

            switch (choix) {
                case "1":
                    System.out.print("Nom : ");
                    String nom = sc.nextLine();
                    System.out.print("Prénom : ");
                    String prenom = sc.nextLine();
                    System.out.print("Téléphone : ");
                    String tel = sc.nextLine();
                    System.out.print("Email : ");
                    String email = sc.nextLine();
                    gestionnaire.ajouterContact(new Contact(nom, prenom, tel, email));
                    break;
                case "2":
                    gestionnaire.afficherTous();
                    break;
                case "3":
                    System.out.print("Rechercher (nom ou prénom) : ");
                    gestionnaire.rechercherContact(sc.nextLine());
                    break;
                case "4":
                    gestionnaire.afficherTous();
                    System.out.print("Index à supprimer : ");
                    try {
                        int idx = Integer.parseInt(sc.nextLine().trim());
                        gestionnaire.supprimerContact(idx);
                    } catch (NumberFormatException e) {
                        System.out.println("Index invalide.");
                    }
                    break;
                case "5":
                    gestionnaire.sauvegarder();
                    break;
                case "0":
                    System.out.println("Sauvegarde automatique...");
                    gestionnaire.sauvegarder();
                    running = false;
                    break;
                default:
                    System.out.println("Option inconnue.");
            }
        }
        sc.close();
        System.out.println("Au revoir !");
    }
}
