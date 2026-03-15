public class Rajkottax extends TaxSystem
{
    public Rajkottax(double area)
    {
        super(area);
    }
    
    @Override
    public double calculatetax()
    {
        return area* 1.2;
    }

    @Override
    public String getcityname()
    {
        return "Rajkot AMC ";
    }
}