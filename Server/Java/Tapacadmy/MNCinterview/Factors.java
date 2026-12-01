import java.util.Scanner;

public class Factors {

    public static void factors(int n){

        int count=0;
        for (int i = 1; i <= n; i++) {
            if (n%i==0) {
                System.out.print(i+" ");
                count++;
            }
           
            
        }
        System.out.println();
        System.out.println(count);
    }
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x= sc.nextInt();

        factors(x);
    }
}
