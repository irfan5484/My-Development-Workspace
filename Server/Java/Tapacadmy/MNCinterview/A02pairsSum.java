public class A02pairsSum {

    public static void pairsSum(int[] ar, int k)
    {
        for (int i = 0; i < ar.length-1; i++) {
            for (int j = i+1; j < ar.length; j++) {


                // // sum of pairs completly divisable by k
                // if((ar[i]+ar[j])%k==0 ){
                //     System.out.print(ar[i]+""+ar[j]);
                //     System.out.print(" ");

                // }

                // sum of pairs equal to k
                if(ar[i]+ar[j]==k ){
                    System.out.print(ar[i]+""+ar[j]);
                    System.out.print(" ");

                }

            }

            System.out.println();
        }
    
    }
    
        



    public static void main(String[] args){
        int[]ar={3,4,1,2,5};
        int k=6;

        pairsSum(ar,k);
    }

}
