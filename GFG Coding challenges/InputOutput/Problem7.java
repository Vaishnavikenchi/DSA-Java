//Input Boolean Value
import java.util.Scanner;

class Problem7 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        boolean a;
        a=sc.nextBoolean();

        System.out.print(a ? 1 : 0);
        sc.close();
    }
}