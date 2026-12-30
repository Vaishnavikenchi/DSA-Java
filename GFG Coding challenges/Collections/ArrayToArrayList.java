package Collections;

import java.util.ArrayList;

class ArrayToArrayList 
{
    public static ArrayList<Integer> fillArrayList(int arr[]) 
    {  
        ArrayList a=new ArrayList<>();
        
        for(int i=0;i<arr.length;i++)
        {
            a.add(arr[i]);
        }
        return a;
    }
}
