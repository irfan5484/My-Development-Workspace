import java.util.Scanner;

public class Prime {
   

    public static boolean CheckPrime(int n){
        if (n==1 || n==0) {
            return false;
        }

        for (int i = 2; i*i < n; i++) {
            if (n%i==0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n= sc.nextInt();
        boolean isPrime=CheckPrime(n);
        if (isPrime) {
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }
}
