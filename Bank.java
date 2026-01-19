import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String name;
    private List<Client> listClient;
    private List<Account> listAccount;

    public Bank(String name) {
        this.name = name;
        this.listClient = new ArrayList<>();
        this.listAccount = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Client> getListClient() {
        return listClient;
    }

    public List<Account> getListAccount() {
        return listAccount;
    }

    public void ajouterClient(Client c) {
        if (!listClient.contains(c)) {
            listClient.add(c);
        }
    }

    public void ajouterCompte(Account a) {
        if (!listAccount.contains(a)) {
            listAccount.add(a);
        }
    }

    public Client trouverClient(int idClient) {
        for (Client c : listClient) {
            if (c.getIdClient() == idClient) {
                return c;
            }
        }
        return null;
    }

    public Account trouverAccount(int numeroCompte){
        for(Account a : listAccount){
            if(a.getNumeroCompte() == numeroCompte){
                return a;
            }
        }
        return null;
    }
}