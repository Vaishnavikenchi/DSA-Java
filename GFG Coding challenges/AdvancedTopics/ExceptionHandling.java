package AdvancedTopics;

class ExceptionHandling
 {
    public int findMin(int a, int b) {

        int add, sub, mul, div;

        
        add = a + b;
        int min = add;

        
        sub = a - b;
        if (sub < min) 
        {
            min = sub;
        }

        
        mul = a * b;
        if (mul < min) {
            min = mul;
        }

        
        try {
            div = Math.floorDiv(a, b);

            if (div < min) {
                min = div;
            }
        }
        catch (ArithmeticException e) {
           
        }

        return min;
    }
}
