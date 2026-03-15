public class Taxdemo
{
    public static TaxSystem gettax(int ch,double area)
    {
        if(ch==1)
        {
            return new Ahmedabadtax(area);
        }
        else if(ch==2)
        {
            return new Surattax(area);
        }
        else if(ch==3)
        {
            return new Rajkottax(area);
        }
        else
        {
            return null;
        }
    }
}