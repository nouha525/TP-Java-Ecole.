
package ecole;

public class Main {

    public static void main(String[] args) {

        Etudiant e1 = new Etudiant("Ali", "Ben Salah",
                "ali@gmail.com", "E001");

        Etudiant e2 = new Etudiant("Sara", "Ahmed",
                "sara@gmail.com", "E002");

        e1.ajouterNote(12);
        e1.ajouterNote(15);
        e1.ajouterNote(18);

        e2.ajouterNote(14);
        e2.ajouterNote(16);

        Enseignant ens1 = new Enseignant("Mohamed", "Trabelsi",
                "mohamed@gmail.com", "Java", 20);

        Enseignant ens2 = new Enseignant("Amira", "Khaldi",
                "amira@gmail.com", "Mathematiques", 15);

        Personne[] personnes = {e1, e2, ens1, ens2};

        for (int i = 0; i < personnes.length; i++) {
            personnes[i].afficherInfos();
            System.out.println("--------------------");
        }
        Cours cours = new Cours("Java POO", ens1);

        cours.ajouterEtudiant(e1);
        cours.ajouterEtudiant(e2);

        cours.afficherMeilleurEtudiant();
    }
}

