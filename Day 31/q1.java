public class q1 {

    static class Node {
        int value;
        Node left, right;

        Node(int value){
            this.value = value;
        }
    }

    public static void main(String[] args) {
        Node a = new Node(3);
        Node b = new Node(4);
        Node c = new Node(2);

        a.left = b;
        a.right = c;

        inorder(a);
        length(a);
    }

    public static void inorder(Node root){
        if(root == null) return;
        inorder(root.left);
        System.out.print(root.value + " ");
        inorder(root.right);
    }

    public static int length(Node root){
        if (root == null) return 0;
        int lst = length(root.left);
        int rst = length(root.right);
        return 1+lst+rst;
}
}