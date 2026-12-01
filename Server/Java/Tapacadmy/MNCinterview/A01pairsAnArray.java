/**
 * ApairsAnArray
 */
public class A01pairsAnArray {

    public static void Pairs(int[] ar){

        for (int i = 0; i < ar.length-1; i++) {
            for (int j = i+1; j < ar.length; j++) {
                System.out.print(ar[i]+""+ar[j]);
                System.out.print(" ");

            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        
        int[]ar={3,2,5,7,1};

        Pairs(ar);

    }
}

