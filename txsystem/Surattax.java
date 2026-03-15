public class Surattax extends TaxSystem
{
    public Surattax(double area)
    {
        super(area);
    }

    @Override
    public double calculatetax()
    {
        return area* 2.5;
    }

    @Override
    public String getcityname()
    {
        return "Surat AMC ";
    }
}