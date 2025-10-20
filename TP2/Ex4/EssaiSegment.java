import java.util.Scanner;
class segment{
    Scanner input=new Scanner(System.in);
    int extr1,extr2;

    public int longeur(int extr1,int extr2){
        while(extr1==extr2){
            System.out.println("le segment doit etre non null");
            extr1=input.nextInt();
            extr2=input.nextInt();}
        return Math.abs(extr1 - extr2);}

    public boolean verif(int x) {
        boolean b=false;
        int min = Math.min(extr1, extr2);
        int max = Math.max(extr1, extr2);
        for(int i=min;i<=max;i++){
            if(x==i){
                b=true;}}
        return b;
    }

    public String toString(int extr1,int extr2){
        this.extr1=extr1;
        this.extr2=extr2;
        return "segment("+extr1+","+extr2+")";
    }

}
public class EssaiSegment{
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        int extr1,extr2,point,origine=0;
        System.out.println("donner extr1: ");
        extr1=input.nextInt();
        System.out.println("donner extr2: ");
        extr2=input.nextInt();
        System.out.println("donner le point: ");
        point=input.nextInt();
        segment segment=new segment();
        //L'affichage de la segment
        System.out.println(segment.toString(extr1,extr2));
        //L'affichage de la longeur de segment
        System.out.println("La longeur de segment: "+segment.longeur(extr1,extr2)+"cm");
        //verif si point appartient au segment
        System.out.println("teste si l point de cordonnée "+point+" appartient au segment: "+segment.verif(point));
    }
}