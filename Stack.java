/**
 * Implements a generic stack.  
 * 
 * @author (names)
 * @version (date)
 */
public class Stack<E> implements StackInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
        }
    }

    private Node<E> head;

    public Stack()
    {
        head = null;
    }

    public void push(E element){
        Node<E> node1 = new Node<E>(element, head);
        head = node1;
    }

    public E pop(){
        if(head == null){
            throw new java.util.EmptyStackException();
        }
        E temp = head.value;
        head = head.next;
        return temp;
    }

    public E peek(){
        if(head == null){
            return null;
        }
        else{
            return head.value;
        }
    }

    public boolean isEmpty(){
        boolean result = false;
        if(head == null){
            result = true;
        }
        return result;
    }

    public void clear(){
        head = null;
    }
    
    public int search(Object obj){
        while(){
            
        }
    }
}
