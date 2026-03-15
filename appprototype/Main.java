public class Main 
{
    public static void main(String[] args) 
    {
        Appicon originalIcon = new Appicon("Camera", "Blue", "Large");
        Appicon clonedIcon   = (Appicon) originalIcon.clone();
        clonedIcon.setColor("Red");               

        System.out.println("Original Appicon :");
        originalIcon.show();
        System.out.println("Clone and Modify Appicon :");
        clonedIcon.show();

        System.out.println("\n=== APPICON COMPARISON ===");
        System.out.println("FIELD      ORIGINAL                    CLONE STATUS");

        System.out.print("name     : " + originalIcon.getName() + "  -->  ");
        if (originalIcon.getName().equals(clonedIcon.getName()))
            System.out.println(clonedIcon.getName() + "           [SAME]");
        else
            System.out.println(clonedIcon.getName() + "           [CHANGED]");

        System.out.print("color    : " + originalIcon.getColor() + "  -->  ");
        if (originalIcon.getColor().equals(clonedIcon.getColor()))
            System.out.println(clonedIcon.getColor() + "            [SAME]");
        else
            System.out.println(clonedIcon.getColor() + "             [CHANGED]");

        System.out.print("size     : " + originalIcon.getSize() + "  -->  ");
        if (originalIcon.getSize().equals(clonedIcon.getSize()))
            System.out.println(clonedIcon.getSize() + "           [SAME]");
        else
            System.out.println(clonedIcon.getSize() + "            [CHANGED]");



        Widget originalWidget = new Widget("Weather", "Ahmedabad", "Gujarat");
        Widget clonedWidget   = (Widget) originalWidget.clone();
        clonedWidget.setData("Mumbai");           
        clonedWidget.setLocation("Maharashtra");   
        
        System.out.println("\nOriginal Widget :");
        originalWidget.show();
        System.out.println("Clone and Modify Widget :");
        clonedWidget.show();

        System.out.println("\n=== WIDGET COMPARISON ===");
        System.out.println("FIELD      ORIGINAL                    CLONE STATUS");

        System.out.print("type     : " + originalWidget.getType() + "  -->  ");
        if (originalWidget.getType().equals(clonedWidget.getType()))
            System.out.println(clonedWidget.getType() + "         [SAME]");
        else
            System.out.println(clonedWidget.getType() + "          [CHANGED]");

        System.out.print("data     : " + originalWidget.getData() + "  -->  ");
        if (originalWidget.getData().equals(clonedWidget.getData()))
            System.out.println(clonedWidget.getData() + "      [SAME]");
        else
            System.out.println(clonedWidget.getData() + "           [CHANGED]");

        System.out.print("location : " + originalWidget.getLocation() + "  -->  ");
        if (originalWidget.getLocation().equals(clonedWidget.getLocation()))
            System.out.println(clonedWidget.getLocation() + "     [SAME]");
        else
            System.out.println(clonedWidget.getLocation() + "       [CHANGED]");
    }
}