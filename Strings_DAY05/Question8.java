public class Question8 {
    public static void main(String[] args) {
        // String s = "ABCD";
        // for(int i = 0;i<s.length();i++){
        //     //a,z
        //     char ch = s.charAt(i);
        //     if(ch>='A' && ch<='Z'){
        //         System.out.println((char)(ch+32));
        //     }
        // }
        StringBuilder sb = new StringBuilder("pratham");
        System.out.println(sb);
        // sb.append('a');
        // System.out.println(sb);
        // sb.append("abcd");
        // System.out.println(sb);
        sb.deleteCharAt(1);
        System.out.println(sb);

        
        

    }
}
