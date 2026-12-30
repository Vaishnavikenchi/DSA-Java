package OOP;

class SalesEmployee {
   
    int id;
    int salary;
    
    SalesEmployee(int i,int s)
    {
        id=i;
        salary=s;
    }
}

class Employee extends SalesEmployee {
   
    int sales;
    
    Employee(int i,int sa,int S)
    {
       super(i,sa);
       sales=S;
       
    }
    
}