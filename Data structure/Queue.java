class Queue<T>
{
    Node<T> head; 
    
    Queue()
    {
        this.head = new Node<T>(null);
    }
    
    ////////////////////////////////////////////////////
    
    public void insert(T val)
    {
        Node<T> newNode = new Node<T>(val);
        
        Node<T> tmp = this.head;
        
        while (tmp.getNext() != null)
        {
            tmp = tmp.getNext();
        }
        
        tmp.setNext(newNode);
    }
    
    /////////////////////////////////////////////////////
    
    public T remove()
    {
        Node<T> valToRemove = this.head.getNext();
        
        this.head.setNext( valToRemove.getNext() );
        
        valToRemove.setNext(null);
        
        return valToRemove.getValue();
    }
    
    //////////////////////////////////////////////////////
    
    public T head()
    {
        return this.head.getNext().getValue();    
    }
    
    
    public boolean isEmpty()
    {
        return this.head.getNext() == null;
    }
    
    //////////////////////////////////////////////////////
    
    public String toString()
    {
        if(this.isEmpty() == true)
        {
            return "[]";
        }
        return this.head.getNext().toString();
    }
    
    
    
    
}