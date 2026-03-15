public abstract class TaxSystem
{
    protected double area;

    public TaxSystem(double area)
    {
        this.area=area;
    }

    public abstract double calculatetax();
    public abstract String getcityname();
}