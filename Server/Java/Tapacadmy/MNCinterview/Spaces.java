public class Spaces {
    
    public static int string(String a){
        int count=0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i)==' ') {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String a="how are you";
        System.out.println(string(a));
    }
}
