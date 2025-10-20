public class test{
    public static void main(String[] args) {
        Compte[] T=new Compte[10];
        for(int i=0;i<10;i++){
            T[i]=new Compte();
            T[i].deposer(200+(100*i));
        }
        for(int i=0;i<10;i++){
            int y=1;
            int s=y+i;
            while(s<10){
                T[i].virerVers(20,T[s]);
                s++;
            }
        }
        for(int i=0;i<10;i++){
            T[i].afficher();
        }
    }
}

