

class Savingsaccount extends Account {
    double tauxInteret;

    public Savingsaccount(int numeroCompte, double solde, String dateInscription, double tauxIntert) {
        super(numeroCompte, solde, dateInscription);
        this.tauxInteret = tauxIntert;

    }

//    @Override
//
//    public void retirer(double montant) {
//        if (solde - montant >= 0) {
//            solde -= montant;
//            System.out.println("votre nouveau solde est " + solde);
//        } else {
//            System.out.println("votre solde insuffisant pour l'operation");
//        }
//    }
    public void appliquerInteret(){
        double interets= solde * tauxInteret/100;
        solde +=interets;
        System.out.println("Intérêts appliqués : " + interets + "  Nouveau solde : " + solde);
    }
}