import java.util.Scanner;
public class pares {
    public static void main(String[] args) {
        Scanner la = new Scanner(System.in);
        int a = la.nextInt();
        int n=la.nextInt();
        int ct=0;
        for(int i=0; i<a; i++){
            n=la.nextInt();
            if(n%2==0){
                ct++;
            }
        }
        if(n%2==0){
            ct++;
        }
        System.out.println(ct);
    }
}   