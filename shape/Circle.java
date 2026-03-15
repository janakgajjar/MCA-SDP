public class Circle extends Shape 
{
    public Circle(String color, boolean filled) 
    { 
      super(color, filled); 
    }

    @Override
    public String draw() 
    { 
      return "Drawing a Circle"; 
    }
    @Override
    public String fillcolor() 
    { 
      return "Filling Circle with " + color; 
    }
}