package hmllm;

public class Node {
    
    /**
     * The node's key value. Once set, it cannot be changed.
     */
    private final String key;
    /**
     * The value that corresponsd to the node's key.
     */
    private String value;
    /**
     * The node that this node points to (next in the list).
     */
    private Node next;

    /**
     * Basic constructor for the node.
     * @param key The node's key value.
     * @param value The value that corresponds to the node's key.
     * @param next The node that this node points to (next in the list).
     */
    public Node(String key, String value, Node next) {
        this.key = key;
        this.value = value;
        this.next = next;
    }

    /**
     * Method to retrieve the key datum
     * @return String The value of the key.
     */
    public String getKey() {
        return key;
    }

    /**
     * Method to retrieve the value datum
     * @param key The key to retrieve the value from.
     * @return String The value.
     */
    public String getValue(String key) {
        return value;
    }

    /**
     * Method to retrieve the Node that this Node points to.
     * @return Node The next node in the linked list.
     */
    public Node next() {
        return next;
    }

    /**
     * Mutator method to set the value of the datum.
     * @param value The value to be set.
     */
    public void setValue(String value) {
        this.value = value;
    }

    /**
     * Mutator method to set the value of the next node.
     * @param next The node to be set.
     */
    public void setNext(Node next) {
        this.next = next;
    }
}