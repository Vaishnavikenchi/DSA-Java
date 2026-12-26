public class Trees {

    int data;
    Trees left;
    Trees right;

    Trees(int data) {
        this.data = data;
        left = null;
        right = null;
    }

    public static void main(String[] args) {

        Trees t = new Trees(10);

        t.left = new Trees(20);
        t.right = new Trees(30);

        System.out.println(t.data);
        System.out.println(t.left.data);
        System.out.println(t.right.data);
    }
}