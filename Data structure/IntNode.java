class IntNode
{
    int value;
    IntNode next;
    
    IntNode(int val)
    {
        this.value = val;
        this.next = null;
    }
    
    IntNode(int val, IntNode node)
    {
        this.value = val;
        this.next = node;
    }
    
    public IntNode getNext()
    {
        return this.next;
    }
    
    public void setNext(IntNode element)
    {
        this.next = element;
    }
    
    public int getValue()
    {
        return this.value;
    }
    
    public void setValue(int val)
    {
        this.value = val;
    }
    
    
    public String toString()
    {
        return this.value +" ->"+this.next;
    }
    
    
    
}