public class Rotate90deLeetCode {
    public static void rotate(int[][] ar){

        // Transpose Matrix
        for (int i = 0; i < ar.length; i++) {

            for (int j = i+1; j < ar.length; j++) {
                int temp=ar[i][j];
                ar[i][j]=ar[j][i];
                ar[j][i]=temp;
            }
            
        }

        //Reverse Matrix
        for (int i = 0; i < ar.length; i++) {
            int left=0, right=ar[0].length-1;
            while (left<right) {
                int temp=ar[i][left];
                ar[i][left]=ar[i][right];
                ar[i][right]=temp; 
                left++;
                right--;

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

    public static void main(String[] args){

        int[][] ar={ {1,6,11,16,21},
                     {2,7,12,17,22},
                     {3,8,13,18,23},
                     {4,9,14,19,24},
                     {5,10,15,20,25} };

        printMatrix(ar);
        System.out.println();
        rotate(ar);

        printMatrix(ar);
        

    }
    
}
