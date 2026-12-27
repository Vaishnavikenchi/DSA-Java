package Operators;

import java.util.*;

class LogicalOperators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean x = sc.nextBoolean();
        boolean y = sc.nextBoolean();

        boolean p=x&&y;
        boolean q=x||y;
        boolean r=!x;
        boolean s=!y;

        System.out.printf("%s %s %s %s", p ? "true" : "false", q ? "true" : "false",
                          r ? "true" : "false", s ? "true" : "false");
        sc.close();
    }
}