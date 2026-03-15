
    public class WindowsCheckbox implements Checkbox{
       private String color = "Blue ";

       @Override
       public String paint(){
        return "Window Checkbox Color is " + color ;
       }
       @Override 
       public String click(){
        return "Window Checkbox is Clicked ";
    }
}
