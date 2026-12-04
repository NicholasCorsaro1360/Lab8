/**
 * Implements a generic queue.
 * 
 * @author (names)
 * @version (date)
 */
public class Queue<E> implements QueueInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;
        private Node<E> previous;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
            this.previous = null;
        }
    }

    private Node<E> head;
    private Node<E> tail;
    
    /**
     * Constructs a queue
     */
    public Queue()
    {
        head = null;
        tail = null;
    }
    
    /**
     * Adds an E element to the end of the queue.
     * @param E element to be added
     */
    public void enqueue(E element){
        if(head == null){
            Node<E> node1 = new Node<E>(element,null);
            head = node1;
            tail = node1;
        }
        else{
            Node<E> node1 = new Node<E>(element,null);
            node1.previous = tail;
            tail.next = node1;
            tail = node1;
        }
    }
    
    /**
     * Returns the value at the front of the queue
     * @return the value of the front of the queue
     */
    public E getFront(){
        if(head == null){
            return null;
        }
        return head.value;
    }
    
    /**
     * checks if the queue is empty
     * @return true/false based on if queue is empty
     */
    public boolean isEmpty(){
        if(head == null){
            return true;
        }
        return false;
    }
    
    /**
     * clears the queue
     */
    public void clear(){
        head = null;
        tail = null;
    }
    
    /**
     * Removes the element from the front of the queue
     */
    public E dequeue(){
        if(head == null){
            return null;
        }
        E val = head.value;
        if(head == tail){
            head = null;
            tail = null;
        }
        else{
            head = head.next;
            head.previous = null;
        }
        return val;
    }
    
    /**
     * Represents the queue structure as a string.
     */
    public String toString(){
        if(head == null){
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Node<E> curr = head;
        while(curr != null){
            sb.append(curr.value);
            if(curr.next != null){
                sb.append(" ");
            }
            curr = curr.next;
        }
        return sb.toString();
    }
}
