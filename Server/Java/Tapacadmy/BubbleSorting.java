import java.util.Scanner;

/**
 * BubbleSorting
 */
public class BubbleSorting {

    static void bubbleSort(int[] ar){

        for (int i = 0; i < ar.length-1; i++) {
            for (int j = 0; j < ar.length-i-1; j++) {
                // if (ar[j]>ar[j+1]) {
                if (ar[j]<ar[j+1]) {    
                    int temp=ar[j];
                    ar[j]=ar[j+1];
                    ar[j+1]=temp;
                }


            }
        }
    }

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int[] ar= new int[n];

        for (int i = 0; i < ar.length; i++) {
            ar[i]=sc.nextInt();
        }

        bubbleSort(ar);

        for (int i = 0; i < ar.length; i++) {
            System.out.print(ar[i]+" ");
        }


    }
}