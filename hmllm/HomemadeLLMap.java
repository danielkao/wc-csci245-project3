package hmllm;

import java.util.Iterator;

/**
 * HomemadeLLMap
 * 
 * An implementation of the HomemadeMap class that uses
 * a completely-homemade linked list on the inside.
 * 
 * @author Thomas VanDrunen
 * CSCI 245, Wheaton College
 * June 30, 2014
 */

public class HomemadeLLMap implements HomemadeMap {

    private Node head;
	
    /**
     * Test whether an association exists for this key.
     * @param key The key to remove
     * @return true if there is an association for this key, false otherwise
     */
    public boolean containsKey(String key) {
        if (head == null) { // Check if the LL is empty
            return false;
        }
        Node current = head; 
        while (current != null) { // If not, go thru the LL and see if there exists a node containing the key.
            if (current.getKey().equals(key)) { return true; }
            else {
                current = current.next();
            }
        }
        return false;
    }
    /**
     * Add an association to the map.
     * @param key The key to this association
     * @param val The value to which this key is associated
     */
    public void put(String key, String val) {
        if (!containsKey(key)) { // If this LL does not contain the key, just add it to the beginning.
            head = new Node(key, val, head);
            return;
        }
        Node current = head; // Otherwise, find the node containing the key and replace the value
        while (current != null) {
            if (current.getKey().equals(key)) {
                current.setValue(val);
                return;
            }
            current = current.next();
        }
    }  

    /**
     * Get the value for a key.
     * @param key The key whose value we're retrieving.
     * @return The value associated with this key, null if none exists
     */
    public String get(String key) {
    	if (containsKey(key) == false) {
            return null;
        } 
        Node current = head;
        while (current != null) {
            if (current.getKey().equals(key)) { // If the key value at this node = key return the value
                return current.getValue(key);
            }
            current = current.next();
        }
        return null;
    }

    /**
     * Get an iterator for all the keys in this map.
     * @return An iterator over the set of keys.
     */
    public Iterator<String> keyIterator() {
    	return new KeyIterator(head); // Call the constructor on the class I made
    }

    
    /**
     * Remove the association for this key.
     * @param key The key to remove
     */   
    public void remove(String key) {
        if (!containsKey(key)) {
            return;
        }
        // If the key is in the head node
        if (head.getKey().equals(key)) {
            head = head.next();
            return;
        }

        Node current = head;
        while (current.next() != null) {
            if (current.next().getKey().equals(key)) {
                Node temp = current.next(); // Temporarily save the memory address of the next node
                current.setNext(temp.next()); // Make this node skip over the next node
                temp.setNext(null); // Unlink the old next node from the node it was pointing to.
                return;
            }
            current = current.next(); // Move to the next node.
        }
    }	
}