public class Square extends Shape 
{
    public Square(String color, boolean filled) { 
     super(color, filled); 
     }

     @Override
    public String draw() { 
     return "Drawing a Square"; 
     }
    
     @Override
    public String fillcolor() { 
     return "Filling Square with " + color; 
     }
}