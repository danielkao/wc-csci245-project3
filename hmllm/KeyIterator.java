package hmllm;
import java.util.Iterator;

public class KeyIterator implements Iterator<String>{
    private Node head; // Entry point to the linked list.

    // Generic constructor to initialize the object and assign the memory address of the head.
    public KeyIterator(Node head) {
        this.head = head;
    }

    public boolean hasNext() { 
        return head != null; // If there are still nodes in the LL, return true else false.
    }

    public String next() {
        String toReturn = head.getKey();
        head = head.next();
        return toReturn; 
    }
}
