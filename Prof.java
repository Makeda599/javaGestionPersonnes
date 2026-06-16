
public class Prof extends Personne {

    private String grade;
    private String specialite;

    
    public Prof(String nom, String prenom, String email, String grade, String specialite) {
        super(nom, prenom, email); 
        this.grade      = grade;
        this.specialite = specialite;
    }

    @Override
    public void afficherInfo() {
        System.out.println("--- Professeur ---");
        super.afficherInfo(); 
        System.out.println("Grade      : " + grade);
        System.out.println("Spécialité : " + specialite);
    }

    public String getGrade()      { return grade; }
    public String getSpecialite() { return specialite; }
}
