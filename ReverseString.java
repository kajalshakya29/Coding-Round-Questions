package CRQ;
class ReverseString {
    public static void main(String[] args) {
        String st="123";
        System.out.println(reverse(st));
    }
    public static String reverse(String str){
        if(str==null)throw new IllegalArgumentException("Null is not the valid input");
        StringBuilder sb=new StringBuilder();
        char[] ch=str.toCharArray();

        for(int i=ch.length-1; i>=0; i--) sb.append(ch[i]);
        return sb.toString();
    }
}