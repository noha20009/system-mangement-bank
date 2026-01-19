public class Person {
    private String nom;
//    private int idPerson ;
    private String telephone;
    private String email;
    private String adresse;

    public Person(String nom, String telephone, String email, String adresse) {
        this.nom = nom;
//        this.idPerson = idPerson;
        this.telephone = telephone;
        this.email = email;
        this.adresse = adresse;
    }

    public String getNom(){
        return  nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

//    public int getIdPerson() {
//        return idPerson;
//    }

//    public void setIdPerson(int idPerson) {
//        this.idPerson = idPerson;
//    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAdresse() {
        return adresse;
    }
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
}

