package LinkedList;

class Node
{
    int data;
    Node next;

    Node(int data)
    {
        this.data=data;
    }
}
class LinkedListMethods
{
    Node head=null;
    Node temp;

    void insertFirst(int data)
    {
       if(head==null)
       {
           head=new Node(data); 
           System.out.println("Data added suucessfully at begining");
       }
       else
       { 
            Node newnode=new Node(data);
            newnode.next=head;
            head=newnode; 
            System.out.println("Data added suucessfully at begining");
       }
    }
    void insertLast(int data)
    {
        if(head==null)
        {
            head=new Node(data);
            System.out.println("Data Added successfully at end..");
        }
        else
        {
            Node newnode=new Node(data);
            temp=head;
            while(temp.next!=null)
            {
                temp=temp.next;    
            }
             temp.next=newnode;
             System.out.println("Data successfully added at end..");
        }
    }
    void display()
    {
        if(head==null)
        {
            System.out.println("Linked List is empty..");
            return;
        }
        else
        {
            temp=head;
            System.out.print("-----Linked List-----");
            while(temp!=null)
            {
                System.out.print(temp.data +" -> ");
                temp=temp.next;
            }
            System.out.print("NULL");
        }
    }
}
public class Main 
{
   public static void main(String args[])
   {
       LinkedListMethods l=new LinkedListMethods();
       l.insertFirst(10);
       l.insertFirst(20);
       l.insertLast(30);
       l.insertLast(40);
       l.display();
   }
}
