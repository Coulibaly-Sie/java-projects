public class Contact {

    private String nom;
    private String prenom;
    private String tel;
    private String email;

    public Contact(String nom, String prenom, String tel, String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.tel = tel;
        this.email = email;
    }

    // getters
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getTel() { return tel; }
    public String getEmail() { return email; }

    // setters
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setTel(String tel) { this.tel = tel; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return prenom + " " + nom + " | tel: " + tel + " | email: " + email;
    }

    // format pour sauvegarder dans le fichier
    public String toFileLine() {
        return nom + ";" + prenom + ";" + tel + ";" + email;
    }

    // reconstruire un contact depuis une ligne du fichier
    public static Contact fromFileLine(String line) {
        String[] parts = line.split(";");
        if (parts.length != 4) return null;
        return new Contact(parts[0], parts[1], parts[2], parts[3]);
    }
}
