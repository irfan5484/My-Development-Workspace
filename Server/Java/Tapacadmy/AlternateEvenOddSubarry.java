public class AlternateEvenOddSubarry
{
   
   public static int subarrycoun(int[] a){
      int count=1, maxcoun=1;
      for(int i=1; i<a.length; i++){
         if(a[i]%2==0 && a[i-1]%2!=0 || a[i]%2!=0 && a[i-1]%2==0){
            
            count++;
            maxcoun=Math.max(count,maxcoun);
            
            
         }
         else{
            count=1;
         }
      }
      return maxcoun;
   }
   
	public static void main(String[] args) {
	   int [] a={8,10,13,14,9};
	   
		System.out.println(subarrycoun(a));
	}
}