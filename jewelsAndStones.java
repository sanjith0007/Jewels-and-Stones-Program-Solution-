public class jewelsAndStones {
    public static void main(String[] args){
       String str1="aAbcAa";
       String str2="aA";
       int i=0;
       int cnt=0;
       while(i<str1.length())
       {
        int j=0;
        while(j<str2.length()){
            if(str1.charAt(i)==str2.charAt(j)){
                cnt++;
                break;
            }
            j++;
        }
         i++;
       }
       System.out.println(cnt);
    }
}
