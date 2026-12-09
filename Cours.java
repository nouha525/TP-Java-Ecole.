
package ecole;

import java.util.ArrayList;

public class Cours {

    private String titre;
    private Enseignant enseignant;
    private ArrayList<Etudiant> etudiants;

    public Cours(String titre, Enseignant enseignant) {
        this.titre = titre;
        this.enseignant = enseignant;
        this.etudiants = new ArrayList<Etudiant>();
    }

    public void ajouterEtudiant(Etudiant etudiant) {
        etudiants.add(etudiant);
    }

    public void afficherMeilleurEtudiant() {

        if (etudiants.isEmpty()) {
            System.out.println("Aucun etudiant inscrit.");
            return;
        }

        Etudiant meilleur = etudiants.get(0);

        for (Etudiant e : etudiants) {
            if (e.calculerMoyenne() > meilleur.calculerMoyenne()) {
                meilleur = e;
            }
        }

        System.out.println("Meilleur etudiant du cours : " + titre);
        meilleur.afficherInfos();
    }
}
