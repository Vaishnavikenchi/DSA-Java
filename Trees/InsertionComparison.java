class Node
{
    int data;
    Node left;
    Node right;

    Node(int data)
    {
        this.data=data;
    }
}
class BinarySearchTree
{
    Node root=null;
    void createRoot(int data)
    {
        root=new Node(data);
    }
    void insert(int data)
    {
        if(root==null)
        {
            root=new Node(data);
            return;
        }
        Node current=root;
        while(true)
        {
        if(data<=current.data)
        {
           if(current.left!=null)
           {
            current=current.left;
           }
           else
           {
            current.left=new Node(data);
            return;
           }
        }
        else
        {
           if(current.right!=null)
           {
            current=current.right;
           }
           else
            {
               current.right=new Node(data);
               return;
           }
        }
    }
    }
        void display()
        {
            System.out.println("Root: "+root.data);
            if(root.left!=null)
            {
                System.out.println("Left: "+root.left.data);
            }
            if(root.right!=null)
            {
                System.out.println("Right: "+root.right.data);
            }
        }
    
}
public class InsertionComparison {

    public static void main(String args[])
    {
        BinarySearchTree b=new BinarySearchTree();
        b.createRoot(10);
        b.insert(5);
        b.insert(12);
        b.insert(3);
        b.insert(6);
        b.display();
    }
    
}
