/**
 * Implements a generic stack.  
 * 
 * @author Nicholas Corsaro
 * @version 12/2/2026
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

    /**
     * Constructs the stack
     */
    public Stack()
    {
        head = null;
    }

    /**
     * Pushes a new element onto the stack
     * @param the element that needs to pushed onto the stack
     */
    public void push(E element){
        Node<E> node1 = new Node<E>(element, head);
        head = node1;
    }

    /**
     * Pops the top item off the stack
     */
    public E pop(){
        if(head == null){
            throw new java.util.EmptyStackException();
        }
        E temp = head.value;
        head = head.next;
        return temp;
    }

    /**
     * Looks at the top items value of the stack an returns it.
     * @return the top items value
     */
    public E peek(){
        if(head == null){
            return null;
        }
        else{
            return head.value;
        }
    }

    /**
     * Checks if the stack is empty
     * @returns true or false
     */
    public boolean isEmpty(){
        boolean result = false;
        if(head == null){
            result = true;
        }
        return result;
    }

    /**
     * Clears the stack of any elements in it
     */
    public void clear(){
        head = null;
    }

    /**
     * Searchs for the value of the input then returns the position of it in
     * the stack
     * @param the object to be looked for
     * @returns the position of the input object
     */
    public int search(Object obj){
        int position = 1;
        Node<E> current = head;
        while(current != null){
            if(obj == null){
                if(current.value == null){
                    return position;
                }
            }
            else if(obj.equals(current.value)){
                return position;
            }
            current = current.next;
            position++;
        }
        return -1;
    }

    /**
     * Returns the stack in a string format
     */
    @Override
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
