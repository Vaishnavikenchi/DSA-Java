package Strings;

class ConstantsVowels
 {
    static int checkString(String s) {
       
        int vowel=0;
        int consonent=0;
        
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch=='a'|| ch=='e' || ch=='i' || ch=='o' || ch=='u')
            {
                vowel=vowel+1;
                
            }
            else
            {
            consonent=consonent+1;
            }
        }
        if(vowel>consonent)
        {
            return 1;
        }
        else if(vowel<consonent)
        {
            return -1;
        }
        else
        {
            return 0;
        }
       
    }
}