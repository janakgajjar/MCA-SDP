public class MacCheckbox implements Checkbox {

    private String color = "Green";

    @Override
    public String paint() {
        return "Mac checkbox color is " + color;
    }

    @Override
    public String click() {
        return "Mac checkbox is clicked";
    }
}
