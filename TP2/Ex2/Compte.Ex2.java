import java.util.Scanner;
public class Compte{
    String nom_de_tituleur;
    int solde=0;
    public Compte(String nom_de_tituleur){
        this.nom_de_tituleur=nom_de_tituleur;
    }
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
        System.out.println("solde de la compte de "+nom_de_tituleur+": "+solde);

    }
}