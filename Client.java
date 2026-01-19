import java.util.ArrayList;
import java.util.List;

public class Client {
    private int idClient;
    private Person person;
    private List<Account> listComptes;

    public Client(int idClient, Person person) {
        this.idClient = idClient;
        this.person = person;
        this.listComptes = new ArrayList<>();
    }

    public int getIdClient() {
        return idClient;
    }

    public Person getPerson() {
        return person;
    }

    public List<Account> getListComptes() {
        return listComptes;
    }

    public void setIdClient(int idClient) {
        this.idClient = idClient;
    }

    public void setListComptes(List<Account> listComptes) {
        this.listComptes = listComptes;
    }

    public void ajouterAccount(Account a) {
        listComptes.add(a);
    }

    public Account trouverCompte(int numeroCompte) {
        for (Account a : listComptes) {
            if (a.getNumeroCompte() == numeroCompte) {
                return a;
            }

        }
        return null;

    }

    public void afficheComptes() {
        if (listComptes.isEmpty()) {
            System.out.println(" ce client n'a aucun compte");
        } else {
            for (Account a : listComptes) {
                System.out.println("numero de compte : " + a.getNumeroCompte()
                        + "solde : " + a.getSolde()
                        + "date : " + a.getDateInscription());
            }
        }
    }

    public boolean supprimerCompte(int numeroCompte) {
        Account compte = trouverCompte(numeroCompte);
        if(compte != null){
            listComptes.remove(compte);
            return true;
        }
        return false;
    }

    public void ajoutercompte(Account compte){
        listComptes.add(compte);
    }

}
