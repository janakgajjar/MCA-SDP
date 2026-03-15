public class Widget implements Mobile 
{
    private String type;
    private String data;
    private String location;

    public Widget(String type, String data, String location) 
    {
        this.type     = type;
        this.data     = data;
        this.location = location;
    }

    public void setData(String data) 
    {
        this.data = data;
    }

    public void setLocation(String location) 
    {
        this.location = location;
    }

    public String getType()     { return type;     }
    public String getData()     { return data;     }
    public String getLocation() { return location; }

    public Mobile clone() 
    {
        return new Widget(type, data, location);
    }

    public void show() 
    {
        System.out.println("Widget: " + type + ", Data: " + data + ", Location: " + location);
    }
}