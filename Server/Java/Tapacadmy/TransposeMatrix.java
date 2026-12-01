
/**
 * TransposeMatrix
 * Time complexity is O(n), Space complexity is O(1)
 * 
 */
public class TransposeMatrix {

// 1.method time complexity is O(n*n), space complexity is O(n*n) 

    static  int[][] transposeMatrix(int [][] ar){

        int[][] res=new int[ar.length][ar.length];

        for (int i = 0; i < ar.length; i++) {
            for (int j = 0; j < ar.length; j++) {
                res[j][i]=ar[i][j];
            }
        }

        return res;
    }

    // 2.method Time complexity is O(n), Space complexity is O(1)

    static void transpose2(int[][] ar){
        for (int i = 0; i < ar.length; i++) {

            for (int j = i+1; j < ar.length; j++) {
                int temp=ar[i][j];
                ar[i][j]=ar[j][i];
                ar[j][i]=temp;
            }
            
        }
    }

    static void printMatrix(int[][] ar){
        for(int i=0; i<ar.length; i++){
            for(int j=0; j<ar.length; j++){
                System.out.print(ar[i][j]+" ");
            }
            System.out.println();
        }
    }



    public static void main(String[] args) {
        int[][] ar={ {1,2,3,4,5},
                     {6,7,8,9,10},
                     {11,12,13,14,15},
                     {16,17,18,19,20},
                     {21,22,23,24,25}};
        printMatrix(ar);
        System.out.println();
        transpose2(ar);
        printMatrix(ar);
        
    }
}



