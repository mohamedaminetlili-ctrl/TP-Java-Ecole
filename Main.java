package ecole;

public class Main {
	public static void main(String[] args) {
		Etudiant e1 = new Etudiant("Ali", "Ahmed", "ali@gmail.com", "E001");
		Etudiant e2 = new Etudiant("Sami", "Mohamed", "sami@gmail.com", "E002");
		e1.ajouterNote(12);
		e1.ajouterNote(16);
		e1.ajouterNote(14);
		
		e2.ajouterNote(15);
		e2.ajouterNote(10);
		Enseignant ens1 = new Enseignant("Amine", "Karim", "amine@gmail", "Java", 20);
		Enseignant ens2 = new Enseignant("Brini", "Adem", "brini@gmail", "Compatibilite", 18);
		Personne[] p = {e1, e2, ens1, ens2};
		for(int i = 0; i < p.length; i++) {
			System.out.println("-----------------------------");
			p[i].afficherInfos();
			
		}
		Cours c1 = new Cours("Java ", ens1,null);
		c1.ajouterEtudiant(e1);
		c1.ajouterEtudiant(e2);
		System.out.println("=====MEILLEUR ETUDIANT=====");	
		c1.afficherMeilleurEtudiant();
	}
}
