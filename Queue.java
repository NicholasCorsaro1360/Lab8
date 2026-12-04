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

    public Queue()
    {
        head = null;
        tail = null;
    }
    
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
    
    public E getFront(){
        if(head == null){
            return null;
        }
        return head.value;
    }
    
    public boolean isEmpty(){
        if(head == null){
            return true;
        }
        return false;
    }
    
    public void clear(){
        head = null;
        tail = null;
    }
    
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
