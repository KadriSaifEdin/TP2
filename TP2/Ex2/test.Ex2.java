import java.util.Scanner;
public class test {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("donner le nombre des titulaires: ");
        //pour refuser la dépassement de la premier instruction
        int n= input.nextInt();
        input.nextLine();
        Compte[] T=new Compte[n];
        for(int i=0;i<n;i++){
            System.out.printf("donner le nom de la compte numero %d: ",i+1);
            String nom_de_titulaire=input.nextLine();
            //appel de la class Compte
            T[i]=new Compte(nom_de_titulaire);
            //fin
            T[i].deposer(200+(100*i));
        }
        System.out.println(" ");
        for(int i=0;i<n;i++){
            int y=1;
            int s=y+i;
            while(s<n){
                T[i].virerVers(20,T[s]);
                s++;
            }
        }
        //affichage
        for(int i=0;i<n;i++){
            T[i].afficher();
        }
    }
}
