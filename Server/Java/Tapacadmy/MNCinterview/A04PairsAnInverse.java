public class A04PairsAnInverse {
   
    public static void inverse(int[] a){
        int count=0;
        for(int i=0; i<a.length-1; i++){
            for(int j=i+1; j<a.length; j++){
                if(a[i] > a[j]){

                    System.out.println(a[i]+" "+a[j]);
                    count++;
                }
            }
        }
        System.out.println(count);
    }

    public static void main (String[] args){

        int [] n={4,3,5,1,6,7};

        inverse(n);

    }
}
