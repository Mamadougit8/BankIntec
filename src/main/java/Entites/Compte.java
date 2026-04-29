package Entites;

import java.util.Date;

public class Compte {
    private int code;
    private float solde;
    private int nbComptes;
    private Date createdDate;
    private Date updated;

    public class compte {
        private int code;
        protected float solde;
        private static int nbComptes;
        public compte() {
            ++nbComptes;
            code = nbComptes;
            this.solde = 0;
        }
        public void verser(float mt) {
            solde += mt;
        }

        public void retirer(float mt) {
            if (mt < solde) solde -= mt;
        }

        public String toString() {
            return ("Code=" + code + " Solde=" + solde);
        }
    }
}
