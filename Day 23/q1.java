public class q1{ // This is our main class

 static class Node{ // We make another class here named Node

    int value; // and this class stores values 
    Node next;

    Node (int val){ //We made a method (function) were we are passing the value from the Class node to this method val
       this.value = val; // This.value means to take value of the class node and that value = val;
    }
}
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);

        System.out.print(a.next);
        a.next = b; 
        System.out.print(b);
    }
}