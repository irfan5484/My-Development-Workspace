public class A03pairsOnePrime {


    public static boolean checkPrime(int n){

        if (n<=1) {
            return false;
        }

        for (int i = 2; i*i <=n; i++) {
            if (n%i==0) {
                return false;
                
            }
            
        }

            return true;
        }

    public static int onePime(int[] ar){

        int count=0;
        for (int i = 0; i < ar.length-1; i++) {
            for (int j = i+1; j < ar.length; j++) {
                if (checkPrime(ar[i]) || checkPrime(ar[j])) {
                    count++;
                }

            }

            
        }
        return count;
    }

    public static void main(String[] args) {
         int[]ar={3,2,5,7,1};

        System.out.println(onePime(ar));
    }
}
