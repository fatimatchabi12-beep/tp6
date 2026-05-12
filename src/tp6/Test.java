package tp6;

import java.util.*;

public class Test {
    public static void main(String[] args) {
        ArrayList<Etudiant> etudiants = new ArrayList<>();
        etudiants.add(new Etudiant(1, "Alice", 15.5));
        etudiants.add(new Etudiant(2, "Bob", 12.0));
        etudiants.add(new Etudiant(3, "Charlie", 18.0));
        etudiants.add(new Etudiant(4, "Diana", 14.0));
        etudiants.add(new Etudiant(5, "Eve", 9.5));

        System.out.println("Tous les etudiants:");
        for (Etudiant e : etudiants) System.out.println(e);

        String rechercheNom = "Charlie";
        for (Etudiant e : etudiants) {
            if (e.getNom().equals(rechercheNom)) {
                System.out.println("Trouve: " + e);
                break;
            }
        }

        int idSup = 2;
        etudiants.removeIf(e -> e.getId() == idSup);
        System.out.println("Apres suppression id " + idSup + ":");
        for (Etudiant e : etudiants) System.out.println(e);

        etudiants.sort(Comparator.comparingDouble(Etudiant::getMoyenne));
        System.out.println("Tries par moyenne croissante:");
        for (Etudiant e : etudiants) System.out.println(e);

        Etudiant meilleur = Collections.max(etudiants, Comparator.comparingDouble(Etudiant::getMoyenne));
        System.out.println("Meilleure moyenne: " + meilleur);

        LinkedList<Client> file = new LinkedList<>();
        file.add(new Client(1, "ClientA"));
        file.add(new Client(2, "ClientB"));
        file.add(new Client(3, "ClientC"));

        System.out.println("File initiale: " + file);
        Client servi = file.poll();
        System.out.println("Client servi: " + servi);
        file.add(new Client(4, "ClientD"));
        System.out.println("Apres ajout en fin: " + file);
        System.out.println("Client en tete: " + file.peek());

        HashSet<String> matieres = new HashSet<>();
        matieres.add("Maths");
        matieres.add("Physique");
        matieres.add("Informatique");
        matieres.add("Maths");
        System.out.println("HashSet (pas de doublon): " + matieres);
        TreeSet<String> matieresTriees = new TreeSet<>(matieres);
        System.out.println("TreeSet trie: " + matieresTriees);

        HashMap<String, Double> notes = new HashMap<>();
        notes.put("Alice", 15.5);
        notes.put("Bob", 12.0);
        notes.put("Charlie", 18.0);
        notes.put("Diana", 14.0);
        System.out.println("Toutes les notes: " + notes);
        System.out.println("Note de Bob: " + notes.get("Bob"));
        notes.put("Bob", 13.5);
        System.out.println("Apres modification Bob: " + notes);
        notes.remove("Diana");
        System.out.println("Apres suppression Diana: " + notes);
        double somme = 0;
        for (double n : notes.values()) somme += n;
        double moyenneClasse = notes.isEmpty() ? 0 : somme / notes.size();
        System.out.println("Moyenne generale: " + moyenneClasse);

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(105, "EtudiantE");
        map.put(102, "EtudiantB");
        map.put(110, "EtudiantF");
        map.put(101, "EtudiantA");
        System.out.println("TreeMap trie: " + map);
        System.out.println("Premier: " + map.firstEntry());
        System.out.println("Dernier: " + map.lastEntry());
        System.out.println("Numeros > 100: " + map.tailMap(101, false));

        ArrayList<Livre> livres = new ArrayList<>();
        HashSet<String> categories = new HashSet<>();
        HashMap<String, Livre> emprunts = new HashMap<>();

        livres.add(new Livre("111", "Java", "Dupont", 2020));
        livres.add(new Livre("222", "Python", "Martin", 2021));
        livres.add(new Livre("333", "C++", "Durand", 2019));
        categories.add("Informatique");
        categories.add("Programmation");

        System.out.println("Livres disponibles:");
        for (Livre l : livres) System.out.println(l);

        String recherche = "Python";
        for (Livre l : livres) {
            if (l.getTitre().equals(recherche)) {
                System.out.println("Livre trouve: " + l);
                break;
            }
        }

        String isbnSup = "222";
        livres.removeIf(l -> l.getIsbn().equals(isbnSup));
        System.out.println("Apres suppression ISBN " + isbnSup + ":");
        for (Livre l : livres) System.out.println(l);

        emprunts.put("EtudiantX", livres.get(0));
        System.out.println("Emprunts: " + emprunts);

        
    }
}