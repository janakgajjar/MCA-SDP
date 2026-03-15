public class Surattax implements TaxSystem {
    private double area;

    public Surattax(double area) {
        this.area = area;
    }

    @Override
    public double calculatetax() {
        return area * 2.5;
    }

    @Override
    public String getcityname() 
    {
        return "Surat AMC";
    }
}