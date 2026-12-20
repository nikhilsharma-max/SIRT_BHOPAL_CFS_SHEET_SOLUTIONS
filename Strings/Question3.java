public class Question3 {
    public static void main(String[] args) {
        String s = "harshitaioure";
        int count = 0;
        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')count++;
        }
        int consonents = s.length()-count;
        System.out.println("Count of consonents: "+consonents);
    }
}
