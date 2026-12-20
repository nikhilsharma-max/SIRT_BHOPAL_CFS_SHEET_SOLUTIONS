public class Question6 {
    public static void main(String[] args) {
        String s = "racecards";
        int n = s.length();
        boolean isPlain = true;
        for(int i = 0;i<n/2;i++){
            if(s.charAt(i)==s.charAt(n-i-1)){

            }else{
                isPlain = false;
                break;
            }
        }
        if(isPlain==true){
            System.out.println("String is palindrome");
        }else{
            System.out.println("String is not palindrome");
        }
    }
}
