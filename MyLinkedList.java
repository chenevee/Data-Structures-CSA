public class MyLinkedList{
    private Node head;
    private int size;

    public MyLinkedList(){
        head = null;
        size = 0;
    }

    public void addFirst(int value){
        Node newNode = new Node(value);
        newNode.next = head;
        size++;
    }

    public void print(){
        System.out.println("[");
        Node current = head;
        while (current!= null){
            System.out.println(current.data);
            if (current.next != null){
                System.out.println(" -> ");
            }
            current = current.next;
        }
        System.out.println(" -> null]");
    }
}