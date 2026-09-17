package Data;
public class Computer
{
    //Declaring variables
    private String type;
    private int startPrice, increaseFactor;

    //Constuctor
    public Computer(String type, int startPrice, int increaseFactor)
    {
        this.type = type;
        this.startPrice = startPrice;
        this.increaseFactor = increaseFactor;
    }

    //Getter/accessor method
    public String getType()
    {
        return type;
    }
//Setter/mutator method
    public void setType(String type)
    {
        this.type = type;
    }
//Getter/accessor method
    public int getStartPrice()
    {
        return startPrice;
    }
//Setter/mutator method
    public void setStartPrice(int startPrice)
    {
        this.startPrice = startPrice;
    }
//Getter/accessor method
    public int getIncreaseFactor()
    {
        return increaseFactor;
    }
//Setter/mutator method
    public void setIncreaseFactor(int increaseFactor)
    {
        this.increaseFactor = increaseFactor;
    }
//tostring mehod
    @Override
    public String toString()
    {
        return super.toString(); 
    }
    
    
}
