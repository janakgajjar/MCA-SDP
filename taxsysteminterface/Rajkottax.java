public class Rajkottax implements TaxSystem {
    private double area;

    public Rajkottax(double area) {
        this.area = area;
    }

    @Override
    public double calculatetax() {
        return area * 1.2;
    }

    @Override
    public String getcityname() {
        return "Rajkot AMC";
    }
}