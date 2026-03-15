public class Main {

    public static void main(String[] args) {
        System.out.println(" Windows UI ");

        GUIFactory windowsFactory = new WindowsFactory();

        Button wButton = windowsFactory.createButton();
        Checkbox wCheckbox = windowsFactory.createCheckbox();

        System.out.println(wButton.paint());
        System.out.println(wButton.click());
        System.out.println(wCheckbox.paint());
        System.out.println(wCheckbox.click());

        System.out.println(" Mac UI ");

        GUIFactory macFactory = new MacFactory();

        Button mButton = macFactory.createButton();
        Checkbox mCheckbox = macFactory.createCheckbox();

        System.out.println(mButton.paint());
        System.out.println(mButton.click());
        System.out.println(mCheckbox.paint());
        System.out.println(mCheckbox.click());
        System.out.println(mCheckbox.click());
    }
}
