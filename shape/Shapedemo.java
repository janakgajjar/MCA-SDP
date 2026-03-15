public class Shapedemo 
{
    public static Shape getShape(String type, String color, boolean filled) 
    {
        if (type == null) return null;
        
        if (type.equalsIgnoreCase("CIRCLE"))
             return new Circle(color, filled);
        else if (type.equalsIgnoreCase("SQUARE")) 
            return new Square(color, filled);
        else if (type.equalsIgnoreCase("OVAL"))
             return new Ovals(color, filled);
        
        return null;
    }
}