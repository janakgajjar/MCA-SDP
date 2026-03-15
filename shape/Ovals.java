public class Ovals extends Shape 
{
    public Ovals(String color, boolean filled) 
    { 
      super(color, filled); 
    }

     @Override
    public String draw() 
    { 
     return "Drawing a Ovals"; 
    }
    @Override
    public String fillcolor() 
    { 
     return "Filling Ovals with " + color; 
    }
}