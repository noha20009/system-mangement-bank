import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank("My Bank");

        Scanner sc= new Scanner(System.in);
        int choix=0;

        while(choix!=8){
            System.out.println("===menu===");
            System.out.println("1.ajouter client ");
            System.out.println("2.créer compte");
            System.out.println("3.affiche compte");
            System.out.println("4.consulter solde");
            System.out.println("5. Dépôt");
            System.out.println("6. Retrait");
            System.out.println("7. supprimer compte");
            System.out.println("8.quitter");
            System.out.println(" votre choix:");
            choix = sc.nextInt();

            switch(choix){
                case 1:
                    sc.nextLine();
                    System.out.println("votre nom");
                    String nom = sc.nextLine();
                    System.out.println("telephone");
                    String telephone = sc.nextLine();
                    System.out.println("adresse");
                    String adresse  = sc.nextLine();
                    System.out.println("email");
                    String email = sc.nextLine();
                    Person  p = new Person(nom,telephone,adresse,email);
                    System.out.println("client id :");
                    int idClient = sc.nextInt();
                    sc.nextLine();
                    Client C = new Client(idClient,p);
                    bank.ajouterClient(C);
                    System.out.println("client ajouté avec succès");
                    Client c = bank.trouverClient(idClient);
                    if(c !=null){
                        System.out.println("nom : " +c.getPerson().getNom());
                    }
                    break;
                case 2:
//                    logique:
//                    Demander l’ID du client
//                    Vérifier s’il existe
//                    Créer un compte
//                    Ajouter le compte AU CLIENT
                    System.out.println("id du client : ");
                    int id_Client = sc.nextInt();
                    sc.nextLine();
                    Client client = bank.trouverClient(id_Client);
                    if(client == null){
                        System.out.println("client introuvable !");
                        break;
                    }
                    System.out.println("numero compte : ");
                    int numeroAccount = sc.nextInt();
                    System.out.println("solde intial : ");
                    double sold = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("date inscription");
                    sc.nextLine();
                    String date = sc.nextLine();
                    Account a = new Account(numeroAccount,sold,date);
                    client.ajoutercompte(a);
                    System.out.println("Compte ajouté au client avec succès ");
                    break;
                case 3:
//                    logique : !!!!!!!!!
//                    l’ID du client
//                    affiche tous ses comptes avec :
//                    numéro du compte
//                    solde
//                    date d’inscription
                    System.out.println("id de client : ");
                    int idclientAffiche = sc.nextInt();
                    sc.nextLine();
                    Client clientAff = bank.trouverClient(idclientAffiche);
                    if(clientAff == null){
                        System.out.println("client introuvable ");
                    }else{
                        System.out.println(" comptes du client : " +clientAff.getPerson().getNom() + ":");
                        clientAff.afficheComptes();
                    }
                    break;
                case 4:
                    System.out.println("id de client : ");
                    int idclientsold = sc.nextInt();
                    sc.nextLine();
                    Client clientsold=bank.trouverClient(idclientsold);
                    if(clientsold == null ){
                        System.out.println("client introuvable ");
                        break;
                    }
                    System.out.println("numero de compte ");
                    int numcomptesold = sc.nextInt();
                    sc.nextLine();
                    Account comptesold = clientsold.trouverCompte(numcomptesold);
                    if(comptesold== null){
                        System.out.println("compte introuvable");
                        break;
                    }
                    System.out.println(" solde actuel : " +comptesold.getSolde() + "dh");
                    break;

                case 5:
                    System.out.println("id du client : ");
                    int idClientDepot = sc.nextInt();
                    sc.nextLine();

                    Client clientDepot = bank.trouverClient(idClientDepot);

                    if (clientDepot == null) {
                        System.out.println("Client introuvable ");
                        break;
                    }

                    System.out.println("numero du compte : ");
                    int numCompteDepot = sc.nextInt();

                    Account compteDepot = clientDepot.trouverCompte(numCompteDepot);

                    if (compteDepot == null) {
                        System.out.println("Compte introuvable ");
                        break;
                    }

                    System.out.println("montant du dépôt : ");
                    double montantDepot = sc.nextDouble();

                    compteDepot.deposer(montantDepot);
                    break;


                case 6:
                    System.out.println("id du client ");
                    int idcompteretirer = sc.nextInt();
                    sc.nextLine();
                    Client clientRetirer = bank.trouverClient(idcompteretirer);
                    if(clientRetirer == null){
                        System.out.println(" client introuvable");
                        break;
                    }
                    System.out.println("numero compte est : ");
                    int numerocompteRetirer = sc.nextInt();
                    Account compteRetirer = clientRetirer.trouverCompte(numerocompteRetirer);
                    if(compteRetirer == null){
                        System.out.println("compte introuvable");
                        break;
                    }
                    System.out.println(" montant  retrait est :  ");
                    double montantRetirer = sc.nextDouble();
                    sc.nextLine();
                    compteRetirer.retirer(montantRetirer);
                    break;
                case 7:
//                    On choisit le client
//                    On choisit le numéro du compte
//                    On supprime ce compte de la liste du client

                    System.out.println("id du client : ");
                    int idclientsupp = sc.nextInt();
                    Client clientsupp = bank.trouverClient(idclientsupp);
                    if(clientsupp== null){
                        System.out.println("client introuvable");
                        break;
                    }
                    System.out.println(" numero du compte a supprimer :");
                    int numerocomptesupp = sc.nextInt();
                     boolean supprimer = clientsupp.supprimerCompte(numerocomptesupp);
                     if(supprimer){
                         System.out.println("compte supprimé");
                     }else{
                         System.out.println("compte introuvable");
                     }
                     break;
                case 8 :
                    System.out.println("quitter");
                    break;
                default:
                    System.out.println("Choix invalide !");
                    break;

            }
            System.out.println();

        }

        sc.close();


    }
}