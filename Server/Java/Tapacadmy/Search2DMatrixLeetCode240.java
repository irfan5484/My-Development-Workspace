public class Search2DMatrixLeetCode240 {
    
    public static boolean searchMatrix(int[][] ar, int target){

        int i=0, j=ar[0].length-1;
        
        while (i<ar.length && j>=0) {
            if (ar[i][j]==target) {
                return true;
            }
            else if (target<ar[i][j]) {
                j--;
            }
            else{
                i++;
            }
        }
        return false;

    }

    public static void main(String[] args) {
        int [][] ar={{1,4,7,11,15},
                     {2,5,8,12,19},
                     {3,6,9,16,22},
                     {10,13,14,17,24},
                     {18,21,23,26,30}};
        int target=100;

        System.out.println(searchMatrix(ar,target));
    }

}
