public class Question4 {
    public static void main(String[] args) {
        String s = "we are studying at cfs";
        int count = 0;
        for(int i = 0;i<s.length();i++){
            if(s.charAt(i)==' ')count++;
        }
        System.out.println("Number of spaces in string s: "+count);
    }
}
