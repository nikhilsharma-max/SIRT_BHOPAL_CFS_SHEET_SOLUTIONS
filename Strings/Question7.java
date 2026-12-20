public class Question7 {
    public static void main(String[] args) {
        String s = "consistenty is the key to success";
        int n = s.length();
        int count = 0;
        char target = 'e';
        for(int i = 0;i<n;i++){
            if(s.charAt(i)==target)count++;
        }
        System.out.println("Count of character e: "+count);
    }
}
