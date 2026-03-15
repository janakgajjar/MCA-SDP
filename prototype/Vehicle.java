public abstract class Vehicle 
{
    protected String model;
    protected String enginetype;
    protected double price;

    public Vehicle(String model, String enginetype, double price) 
    {
        this.model = model;
        this.enginetype = enginetype;
        this.price = price;
    }

    public abstract Vehicle clone();

    public void showDetails() 
    {
        System.out.println("Model: " + model);
        System.out.println("Engine Type: " + enginetype);
        System.out.println("Price: " + price);
    }
}