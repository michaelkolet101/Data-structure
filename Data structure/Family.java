class Family
{
    private String name;
    private int numOfPersons;
    
    public Family(String name, int numOfPersons)
    {
        this.name = name;
        this.numOfPersons = numOfPersons;
    }
    
    public String toString()
    {
        String str = "";
        str += "\nname of the family is: " + this.name;
        str += "\nnumber of prsons in the family is: " + this.numOfPersons;
        
        return str;
    }
    
    
    
}