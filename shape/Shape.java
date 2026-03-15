public abstract class Shape 
{
    protected String color;
    protected boolean filled;

    public Shape(String color, boolean filled) 
    {
        this.color = color;
        this.filled = filled;
    }
    public abstract String draw();
    public abstract String fillcolor();
}