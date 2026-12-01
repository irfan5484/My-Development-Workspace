public class ReverseColumn {

    static void revers(int[][] ar){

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


    public static void main(String[] args) {
        int[][] ar={ {1,2,3,4,5},
                     {6,7,8,9,10},
                     {11,12,13,14,15},
                     {16,17,18,19,20},
                     {21,22,23,24,25}};

        printMatrix(ar);
        System.out.println();
        revers(ar);

        printMatrix(ar);

        
    }
}
