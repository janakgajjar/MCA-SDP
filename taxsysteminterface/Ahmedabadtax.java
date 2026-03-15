public class Ahmedabadtax implements TaxSystem {
    private double area;

    public Ahmedabadtax(double area) {
        this.area = area;
    }

    @Override
    public double calculatetax() {
        return area * 1.5;
    }

    @Override
    public String getcityname() {
        return "Ahmedabad AMC";
    }
}