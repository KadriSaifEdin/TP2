import java.util.Scanner;
public class Compte{
    int solde=0;
    void deposer(int montant){
        solde=solde+montant;
    }
    void retirer(int montant){
        solde=solde-montant;
    }
    void virerVers(int montant,Compte destination){
        retirer(montant);
        destination.deposer(montant);
    }
    void afficher(){
        System.out.println("solde de la compte actuelle: "+solde);
    }
}