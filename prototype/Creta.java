public class Creta extends Vehicle 
{

    public Creta(String model, String enginetype, double price) 
    {
        super(model, enginetype, price);
    }

    @Override
    public Vehicle clone() 
    {
        return new Creta(this.model, this.enginetype, this.price);
    }
}