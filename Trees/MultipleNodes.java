public class MultipleNodes {
    
    int data;
    MultipleNodes left;
    MultipleNodes right;
    
    MultipleNodes(int data)
    {
        this.data=data;
        left=null;
        right=null;
    }

public static void main(String args[])
{

    MultipleNodes m=new MultipleNodes(10);

    m.left=new MultipleNodes(20);
    m.right=new MultipleNodes(30);

    m.left.left=new MultipleNodes(40);
    m.left.right=new MultipleNodes(50);

    System.out.println(m.data);
    System.out.println(m.left.data);
    System.out.println(m.right.data);
    System.out.println(m.left.left.data);
    System.out.println(m.left.right.data);
}
}
