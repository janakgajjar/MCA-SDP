public class Appicon implements Mobile 
{
    private String name;
    private String color;
    private String size;
    
    public Appicon(String name, String color, String size) 
    {
        this.name  = name;
        this.color = color;
        this.size  = size;
    }

    public void setColor(String color) 
    {
        this.color = color;
    }

    public void setSize(String size) 
    {
        this.size = size;
    }

    public String getName()  { return name;  }
    public String getColor() { return color; }
    public String getSize()  { return size;  }

    public Mobile clone() 
    {
        return new Appicon(name, color, size);
    }

    public void show() 
    {
        System.out.println("AppIcon: " + name + ", Color: " + color + ", Size: " + size);
    }
}