public class Suv extends Vehicle 
{

    public Suv(String model, String enginetype, double price) 
    {
        super(model, enginetype, price);
    }

    @Override
    public Vehicle clone() 
    {
        return new Suv(this.model, this.enginetype, this.price);
    }
}