public class MedianOfRowMatrix {


    static int findMedian(int[][] matrix){
        int min=matrix[0][0];
        int max=matrix[0][0];
        int medianPos=(matrix.length*matrix[0].length+1)/2;

        for (int i = 0; i < matrix.length; i++) {
            if (matrix[i][0]<min) {
                min=matrix[i][0];
            }
            if (matrix[i][matrix[0].length-1]>max) {
                max=matrix[i][matrix[0].length-1];
                
            }
        }
        while (min < max) {
            int mid=(min+max)/2;
            int count=0;
            for (int i = 0; i < matrix.length; i++) {
                int x=findcount(matrix[i], mid);
                count=count+x;
            }
            if (count<medianPos) {
                min=mid+1;

            }
            else{
                max=mid;
            }
        }
        return min;

    
    }
    static int findcount(int[] ar, int mid){
        int count=0;
        for (int i = 0; i < ar.length; i++) {
            if (ar[i]<=mid) {
                count++;
            }
            else{
                break;
            }
        }
        return count;

    }

    public static void main(String[] args){

        int[][] matrix={ {5,11,20,35,45},
                         {1,2,3,4,6},
                         {13,15,16,19,21} };

        int median= findMedian(matrix);
        System.out.println(median);
        

    }

}
