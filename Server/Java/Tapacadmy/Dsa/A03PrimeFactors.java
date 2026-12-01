import java.util.Scanner;

public class A03PrimeFactors {


    public static void factors(int n){

        int i=2;

        while (i*i<=n) {
            while (n%i==0) {
            System.out.print(i+"*");
            n=n/i;
            
        }
        i++;
        }

        if (n>1) {
            System.out.println(n);
        }

        

    }
    
    // public static void factors(int n){

    //     int i=2;

    //     while (n>1) {
    //         while (n%i==0) {
    //         System.out.println(i);
    //         n=n/i;
            
    //     }
    //     i++;
    //     }

        

    // }


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        factors(a);
    }
}
