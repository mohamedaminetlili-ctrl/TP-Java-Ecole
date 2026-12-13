package ecole;

import java.util.ArrayList;

public class Cours {
	private String intitulé;
	private Enseignant enseignantResponsable;
	private ArrayList<Etudiant> etudiants;
	public Cours(String intitulé, Enseignant enseignantResponsable, ArrayList<Etudiant> etudiants) {
		this.intitulé = intitulé;
		this.enseignantResponsable = enseignantResponsable;
		this.etudiants= new ArrayList<Etudiant>();
	}
	public void ajouterEtudiant(Etudiant e) {
		etudiants.add(e);
	}
	public void afficherMeilleurEtudiant() {
		if(etudiants.isEmpty()) {
			System.out.println("Aucun etudiant inscrit");
			return;
		}
		else {
			Etudiant meilleur = etudiants.get(0);
			for(int i = 1; i < etudiants.size(); i++) {
				if(etudiants.get(i).calculermoyenne() > meilleur.calculermoyenne()) {
					meilleur = etudiants.get(i);
				}
			}
			System.out.println("Meilleur Etudiant :" + meilleur.getNom());
			System.out.println("Moyenne :" + meilleur.calculermoyenne());
		}
	}
}
