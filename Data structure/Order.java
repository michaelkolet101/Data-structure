public class Order {
    private int id;
    private int count;



    public Order(int id, int count)
    {
        this.id = id;
        this.count = count;
    }


    public int getId()
    {
        return this.id;
    }


    public int getCount()
    {
        return this.count;
    }


    public void setId(int newId)
    {
        this.id = newId;
    }

    public void setCount(int newCount)
    {
        this.count = newCount;
    }   

    public String toString()
    {
        String str = "";
        str += "\norder id is: " + this.id;
        str += "\nnumber of items in the order is: " + this.count;

        return str;
    }
}
