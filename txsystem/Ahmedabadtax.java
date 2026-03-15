public class Ahmedabadtax extends TaxSystem
{
    public Ahmedabadtax(double area)
    {
        super(area);
    }

    @Override
    public double calculatetax()
    {
        return area* 1.5;
    }

    @Override
    public String getcityname()
    {
        return " Ahmedabad AMC ";
    }
}