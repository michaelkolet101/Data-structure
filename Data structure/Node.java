class Node<T>
{
    private T value;
    private Node<T> next;
    
    Node (T data)
    {
        this.value = data;
        this.next = null;
    }
    
    public T getValue()
    {
        return this.value;
    }
    
    public Node<T> getNext()
    {
        return this.next;
    }
    
    public void setValue(T newValue)
    {
        this.value = newValue;
    }
    
    public void setNext(Node<T> element)
    {
        this.next = element;
    }
    
    public boolean hasNext()
    {
        return this.next != null;
    }
    
    
    public String toString()
    {
        return this.value +" ->"+this.next;
    }
    
}