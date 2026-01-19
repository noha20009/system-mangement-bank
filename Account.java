

    public class Account {

        public int numeroCompte;
        protected double solde;
        protected String dateInscription;

        public Account(int numeroCompte, double solde, String dateInscription) {
            this.numeroCompte = numeroCompte;
            this.solde = solde;
            this.dateInscription = dateInscription;
        }

        public int getNumeroCompte() {
            return numeroCompte;
        }

        public void setNumeroCompte(int numeroCompte) {
            this.numeroCompte = numeroCompte;
        }

        public double getSolde() {
            return solde;
        }

        public void setSolde(double solde) {
            this.solde = solde;
        }

        public String getDateInscription() {
            return dateInscription;
        }

        public void setDateInscription(String dateInscription) {
            this.dateInscription = dateInscription;
        }

        public void deposer(double montant) {
            if (montant > 0) {
                solde += montant;
            } else {
                System.out.println("Veuillez saisir un montant supérieur à zéro");
            }
        }

        public void retirer(double montant) {
            if (solde - montant >= 0) {
                solde -= montant;
                System.out.println("votre nouveau solde est " + solde);
            } else {
                System.out.println("votre solde insuffisant pour l'operation");
            }
        }

        public void consultersold(){
            System.out.println("votre solde actuel est : " +solde );
        }
}

