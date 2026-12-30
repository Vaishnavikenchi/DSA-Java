package Strings;

class Substring
 {
    String substring(String s, int l, int r) {
       
        String result="";
        for(int i=l;i<=r;i++)
        {
            result=result+s.charAt(i);
            
        }
        return result;
    }
}
