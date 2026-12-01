/**
 * Matrix
 */
public class Matrix {

    public static void zigZag(int[][] ar){
        for(int i =0; i<ar.length; i++){
            if (i%2==0) {
                System.out.println();
                for(int j=0; j<ar[i].length; j++){
                    System.out.print(ar[i][j]+" ");
                    
                }
                
            }

            else{
                System.out.println();
                for(int j=ar[i].length-1; j>=0; j--){
                    
                    System.out.print(ar[i][j]+" ");
                }
            }
        }
    }

    public static void main(String[] args) {
        int[][] ar={ {1,2,3,4,},
                     {5,6,7,8,},
                     {9,10,11,12,},
                     {13,14,15,16} };
        zigZag(ar);                       
    }
}