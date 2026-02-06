public class palindromUsingStrBuff {
    public static void main(String [] args){
        String str  = "madam";
        StringBuffer sb = new StringBuffer(str);
        sb.reverse();
        sb.toString();
        if(str.equals(sb.toString())){
            System.out.println(str + " is a palindrom");
        }else{
            System.out.println(str + " is not a palindrom");    
    }
}
}