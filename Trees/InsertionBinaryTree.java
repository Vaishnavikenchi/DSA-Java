class Node 
{
    int data;
    Node left;
    Node right;

    Node(int data)
    {
        this.data=data;
        left=null;
        right=null;
    }
}
class BinaryTree
{
    Node root;
    void createRoot(int data)
    {
        root=new Node(data);
    }
    void insertLeft(int data)
    {
        root.left=new Node(data);
    }
    void insertRight(int data)
    {
        root.right=new Node(data);
    }
}
public class InsertionBinaryTree
{
    public static void main(String args[])
    {
       BinaryTree b=new BinaryTree();
       b.createRoot(10);
       b.insertLeft(20);
       b.insertRight(30);
       b.root.left.left=new Node(40);
       b.root.left.right=new Node(50);
       b.root.right.left=new Node(60);
       b.root.right.right=new Node(70);

       System.out.println(b.root.data);
       System.out.println(b.root.left.data);
       System.out.println(b.root.right.data);
       System.out.println(b.root.left.left.data);
       System.out.println(b.root.left.right.data);
       System.out.println(b.root.right.left.data);
       System.out.println(b.root.right.right.data);
    


    }
}
