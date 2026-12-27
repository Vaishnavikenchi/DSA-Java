//Print with separator
import java.util.Scanner;

class Problem4 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        String separator = sc.nextLine();
        
        System.out.print(s1+separator+s2);
        sc.close();
    }
}