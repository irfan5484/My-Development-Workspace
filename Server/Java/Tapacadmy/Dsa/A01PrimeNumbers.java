import java.util.*;
/**
 * primeNumbers
 */
public class A01PrimeNumbers {

    public static boolean isprime(int n){

        if(n==1 || n==0){
            return false;
        }

        if(n==2 || n==3){
            return true;
        }
        if(n%2==0 || n%3==0){
            return false;
        }
        for(int i=5; i*i<=n; i=i+6){
            if(n%i==0 || n%(i+2)==0){
                return false;
            }
        }


        // // O(sqrt(n))
        // if(n==1 || n==0){
        //     return false;
        // }

        // for (int i = 2; i <=Math.sqrt(n); i++) {
        //     if(n%i==0){
        //         return false;
        //     }
        // }    



        // if(n==1 || n==0){
        //     return false;
        // }
        // for (int i = 2; i <=n/2; i++) {
        //     if(n%i==0){
        //         return false;
        //     }
            
       // }
        return true;

    }

    public static void main(String[] args) {
        // int a=8;
        // System.out.println(isprime(a));

        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.println(isprime(a));

    }
}